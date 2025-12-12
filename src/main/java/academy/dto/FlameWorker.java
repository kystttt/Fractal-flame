package academy.dto;

import academy.core.Histogram;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;

/**
 * Рабочий поток рендеринга фрактала пламени, выполняет заданное число итараций и
 * накапливает результат в локальной гистограмме
 * @param cfg параметры рендера
 * @param functions список функций пламени, из которых случайно выбирается
 * @param iterations количество итераций, выполняемых этим воркером
 * @param seed зерно генератора случайных чисел
 */
public record FlameWorker(RendererConfig cfg, List<FlameFunction> functions, long iterations,
                          long seed) implements Callable<Histogram> {
    private static final Logger log = LoggerFactory.getLogger(FlameWorker.class);

    /**
     * Запускает цикл итераций и возвращает заполненную гистограмму
     * @return локальная гистограмма, содержащая накопленные выборки
     */
    @Override
    public Histogram call() {
        Histogram hist = new Histogram(cfg.width(), cfg.height());
        Random rng = new Random(seed);

        double[] cumulative = buildCumulative(functions);

        Vec2 p = new Vec2(0.0, 0.0);
        ColorD col = new ColorD(0.0, 0.0, 0.0);

        long warmup = Math.min(100L, iterations / 10);
        long progressStep = iterations / 10;
        if (progressStep == 0) {
            progressStep = iterations;
        }
        for (long i = 0; i < iterations; i++) {
            FlameFunction f = pickFunction(functions, cumulative, rng.nextDouble());
            p = f.apply(p);
            col = ColorD.mix(col, f.color());

            if (i >= warmup) {
                int px = worldToPixelX(p.x());
                int py = worldToPixelY(p.y());
                hist.addSample(px, py, col);
            }
            if (i > 0 && i % progressStep == 0) {
                int percent = (int) ((i * 100) / iterations);
                log.info("Worker {} progress: {}% ({} / {})",
                    Thread.currentThread().getName(), percent, i, iterations);
            }
        }
        log.debug("Worker finished: iterations={}, seed={}", iterations, seed);
        return hist;
    }

    /**
     * Строит массив накопленных весов для списка функций
     * @param funcs список функций пламени
     * @return массив таких же размеров, где каждый элемент - сумма весов
     * от начала списка до текущего индекса
     */
    private double[] buildCumulative(List<FlameFunction> funcs) {
        double[] cum = new double[funcs.size()];
        double sum = 0.0;
        for (int i = 0; i < funcs.size(); i++) {
            sum += Math.max(0.0, funcs.get(i).probabilityWeight());
            cum[i] = sum;
        }
        if (sum == 0) {
            for (int i = 0; i < funcs.size(); i++) cum[i] = i + 1;
        }
        return cum;
    }

    private FlameFunction pickFunction(List<FlameFunction> funcs,
                                       double[] cumulative,
                                       double r) {
        double total = cumulative[cumulative.length - 1];
        double x = r * total;
        int lo = 0, hi = cumulative.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (x < cumulative[mid]) hi = mid;
            else lo = mid + 1;
        }
        return funcs.get(lo);
    }

    private int worldToPixelX(double x) {
        double t = (x - cfg.minX()) / (cfg.maxX() - cfg.minX());
        return (int) (t * (cfg.width() - 1));
    }

    private int worldToPixelY(double y) {
        double t = (y - cfg.minY()) / (cfg.maxY() - cfg.minY());
        return (int) ((1.0 - t) * (cfg.height() - 1));
    }
}
