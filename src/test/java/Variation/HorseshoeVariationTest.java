package Variation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.core.Variation.HorseshoeVariation;
import academy.dto.Vec2;
import org.junit.jupiter.api.Test;

class HorseshoeVariationTest {

    @Test
    void apply_shouldMatchImplementationFormulaWithWeight() {
        HorseshoeVariation v = new HorseshoeVariation();

        double x = 0.5;
        double y = 0.1;
        double w = 1.2;
        Vec2 res = v.apply(x, y, w);
        double r = Math.sqrt(x * x + y * y);
        if (r < 1e-12) {
            r = 1e-12;
        }
        double expectedX = w * ((x - y) / r);
        double expectedY = w * ((x + y) / r);

        assertEquals(expectedX, res.x(), 1e-9);
        assertEquals(expectedY, res.y(), 1e-9);
    }

    @Test
    void apply_pointOnXAxis_returnsEqualCoordinatesWithSignOfX() {
        HorseshoeVariation v = new HorseshoeVariation();
        double x = 0.7;
        double y = 0.0;
        double w = 1.0;
        Vec2 res = v.apply(x, y, w);
        double expected = x >= 0 ? w : -w;

        assertEquals(expected, res.x(), 1e-9);
        assertEquals(expected, res.y(), 1e-9);
    }
}
