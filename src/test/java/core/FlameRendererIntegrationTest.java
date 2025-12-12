package core;

import academy.core.Flame.FlameRenderer;
import academy.core.Variation.LinearVariation;
import academy.dto.ColorD;
import academy.dto.FlameFunction;
import academy.dto.RendererConfig;
import academy.dto.WeightedVariation;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlameRendererIntegrationTest {

    @Test
    void renderSingle_shouldProduceNonEmptyImageWithConfiguredSize() throws Exception {
        int width = 200;
        int height = 150;
        long iterations = 5000L;
        long seed = 42L;

        RendererConfig cfg = new RendererConfig(
            width, height,
            iterations,
            seed,
            1,
            2.2,
            -1.5, 1.5,
            -1.0, 1.0
        );

        LinearVariation variation = new LinearVariation();
        WeightedVariation wv = new WeightedVariation(variation, 1.0);

        FlameFunction func = new FlameFunction(
            0.6, 0.0, 0.0,
            0.0, 0.6, 0.0,
            1.0,
            ColorD.fromAwt(Color.WHITE),
            List.of(wv)
        );

        FlameRenderer renderer = new FlameRenderer(cfg, List.of(func));

        BufferedImage img = renderer.renderSingle();

        assertEquals(width, img.getWidth());
        assertEquals(height, img.getHeight());

        boolean hasNonBlack = false;
        for (int x = 0; x < width && !hasNonBlack; x++) {
            for (int y = 0; y < height && !hasNonBlack; y++) {
                if (img.getRGB(x, y) != 0x000000) {
                    hasNonBlack = true;
                }
            }
        }
        assertTrue(hasNonBlack, "Image must contain at least one non-black pixel");
    }
}
