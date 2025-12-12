package Variation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.core.Variation.SinusoidalVariation;
import academy.dto.Vec2;
import org.junit.jupiter.api.Test;

class SinusoidalVariationTest {

    @Test
    void apply_shouldApplySinToEachCoordinateWithWeight() {
        SinusoidalVariation v = new SinusoidalVariation();
        double x = 0.5;
        double y = -0.3;
        double w = 1.7;
        Vec2 res = v.apply(x, y, w);
        double expectedX = Math.sin(x) * w;
        double expectedY = Math.sin(y) * w;

        assertEquals(expectedX, res.x(), 1e-9);
        assertEquals(expectedY, res.y(), 1e-9);
    }

    @Test
    void apply_zeroPointShouldStayZero() {
        SinusoidalVariation v = new SinusoidalVariation();

        Vec2 res = v.apply(0.0, 0.0, 2.0);

        assertEquals(0.0, res.x(), 1e-9);
        assertEquals(0.0, res.y(), 1e-9);
    }
}
