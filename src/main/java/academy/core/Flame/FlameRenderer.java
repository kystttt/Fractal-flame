package academy.core.Flame;

import academy.dto.FlameFunction;
import academy.dto.FlameWorker;
import academy.dto.RendererConfig;
import academy.core.*;
import academy.core.HistogramToImageConverter;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * Рендер фрактального пламени, рендерит картинку либо в 1, либо в несколько потоков
 */
public class FlameRenderer {

    private final RendererConfig cfg;
    private final List<FlameFunction> functions;
    private final HistogramToImageConverter converter;

    public FlameRenderer(RendererConfig cfg, List<FlameFunction> functions) {
        this.cfg = cfg;
        this.functions = functions;
        this.converter = new HistogramToImageConverter(cfg.gamma());
    }

    /**
     * Рендерит изображение в 1 потоке
     * @return сгенерированное изображение фрактал
     */
    public BufferedImage renderSingle() {
        FlameWorker worker = new FlameWorker(cfg, functions, cfg.iterations(), cfg.seed());
        Histogram hist = worker.call();
        return converter.convert(hist);
    }

    /**
     * Рендерит изображение в несколько потоков
     * @return сгенерированное изображение фрактала
     * @throws ExecutionException если вычисление в одном из потоков завершилось с ошибкой
     * @throws InterruptedException если текущий поток был прерван во время ожидания
     */
    public BufferedImage renderMulti() throws ExecutionException, InterruptedException {
        int threads = Math.max(1, cfg.threads());
        long baseIterations = cfg.iterations() / threads;
        long rest = cfg.iterations() % threads;

        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Future<Histogram>> futures = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            long it = baseIterations + (i < rest ? 1 : 0);
            long seed = cfg.seed() + i * 1000L;
            FlameWorker worker = new FlameWorker(cfg, functions, it, seed);
            futures.add(pool.submit(worker));
        }

        Histogram result = new Histogram(cfg.width(), cfg.height());
        for (Future<Histogram> f : futures) {
            Histogram h = f.get();
            result.merge(h);
        }
        pool.shutdown();

        return converter.convert(result);
    }
}

