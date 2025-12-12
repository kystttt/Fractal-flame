package academy.core.Flame;

import academy.core.*;
import academy.core.HistogramToImageConverter;
import academy.dto.FlameFunction;
import academy.dto.FlameWorker;
import academy.dto.RendererConfig;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Рендер фрактального пламени, рендерит картинку либо в 1, либо в несколько потоков */
public class FlameRenderer {
    private static final Logger log = LoggerFactory.getLogger(FlameRenderer.class);
    private final RendererConfig cfg;
    private final List<FlameFunction> functions;
    private final HistogramToImageConverter converter;

    public FlameRenderer(RendererConfig cfg, List<FlameFunction> functions) {
        this.cfg = cfg;
        this.functions = functions;
        this.converter = new HistogramToImageConverter(cfg.gamma(), cfg.gammaCorrection());
    }

    /**
     * Рендерит изображение в 1 потоке
     *
     * @return сгенерированное изображение фрактал
     */
    public BufferedImage renderSingle() {
        long start = System.nanoTime();
        log.info("Starting single-thread render: iterations={}", cfg.iterations());
        FlameWorker worker = new FlameWorker(cfg, functions, cfg.iterations(), cfg.seed());
        Histogram hist = worker.call();
        BufferedImage img = converter.convert(hist);
        long end = System.nanoTime();
        long ms = (end - start) / 1_000_000L;
        double sec = ms / 1000.0;
        double speed = (sec > 0.0) ? cfg.iterations() / sec : 0.0;
        log.info(
                "Render (single-thread) finished in {} ms (~{} s), speed ≈ {} iterations/sec",
                ms,
                sec,
                String.format("%.2f", speed));
        return img;
    }

    /**
     * Рендерит изображение в несколько потоков
     *
     * @return сгенерированное изображение фрактала
     * @throws ExecutionException если вычисление в одном из потоков завершилось с ошибкой
     * @throws InterruptedException если текущий поток был прерван во время ожидания
     */
    public BufferedImage renderMulti() throws ExecutionException, InterruptedException {
        long start = System.nanoTime();
        int threads = Math.max(1, cfg.threads());
        long baseIterations = cfg.iterations() / threads;
        long rest = cfg.iterations() % threads;
        log.info("Starting multi-thread render: threads={}, totalIterations={}", threads, cfg.iterations());
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Future<Histogram>> futures = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            long it = baseIterations + (i < rest ? 1 : 0);
            long seed = cfg.seed() + i * 1000L;
            log.debug("Submitting worker {} with iterations={}, seed={}", i, it, seed);
            FlameWorker worker = new FlameWorker(cfg, functions, it, seed);
            futures.add(pool.submit(worker));
        }

        Histogram result = new Histogram(cfg.width(), cfg.height());
        for (int i = 0; i < futures.size(); i++) {
            try {
                Histogram h = futures.get(i).get();
                log.debug("Merging histogram from worker {}", i);
                result.merge(h);
            } catch (ExecutionException | InterruptedException e) {
                log.error("Error in worker {}", i, e);
                pool.shutdownNow();
                throw e;
            }
        }
        pool.shutdown();
        BufferedImage img = converter.convert(result);

        long end = System.nanoTime();
        long ms = (end - start) / 1_000_000L;
        double sec = ms / 1000.0;
        double speed = (sec > 0.0) ? cfg.iterations() / sec : 0.0;

        log.info(
                "Render (multi-thread, {} threads) finished in {} ms (~{} s), speed ≈ {} iterations/sec",
                threads,
                ms,
                sec,
                String.format("%.2f", speed));
        return img;
    }
}
