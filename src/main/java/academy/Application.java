package academy;

import academy.core.Flame.FlameRenderer;
import academy.dto.AppConfig;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;

public class Application {

    private static final Logger log = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        long appStart = System.nanoTime();
        log.info("Application started with args: {}", Arrays.toString(args));

        try {
            AppConfigFactory factory = new AppConfigFactory();
            AppConfig cfg = factory.create(args);

            log.info("Configuration built. Source: {}, outputPath: {}",
                cfg.source(), cfg.outputPath());

            FlameRenderer renderer = new FlameRenderer(
                cfg.rendererConfig(),
                cfg.functions()
            );

            BufferedImage img;
            int threads = cfg.rendererConfig().threads();
            if (threads <= 1) {
                log.info("Rendering in SINGLE-thread mode (threads = {})", threads);
                img = renderer.renderSingle();
            } else {
                log.info("Rendering in MULTI-thread mode (threads = {})", threads);
                img = renderer.renderMulti();
            }

            ImageIO.write(img, "png", new File(cfg.outputPath()));
            log.info("Image successfully written to {}", cfg.outputPath());
        } catch (IllegalArgumentException e) {
            log.error("Ошибка в параметрах: {}", e.getMessage(), e);
        } catch (IOException e) {
            log.error("Ошибка ввода-вывода (конфиг или запись результата)", e);
        } catch (Exception e) {
            log.error("Необработанная ошибка", e);
        } finally {
            long appEnd = System.nanoTime();
            long appMs = (appEnd - appStart) / 1_000_000L;
            log.info("Application finished. Total time: {} ms (~{} s)", appMs, appMs / 1000.0);
        }
    }
}
