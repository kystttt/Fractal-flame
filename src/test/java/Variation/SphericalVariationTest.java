package Variation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.core.Variation.SphericalVariation;
import academy.dto.Vec2;
import org.junit.jupiter.api.Test;

class SphericalVariationTest {

    @Test
    void apply_shouldMapPointToSphereWithWeight() {
        SphericalVariation v = new SphericalVariation();

        double x = 0.4;
        double y = -0.2;
        double w = 0.8;
        Vec2 res = v.apply(x, y, w);
        double r2 = x * x + y * y;
        double factor = w / r2;
        double expectedX = x * factor;
        double expectedY = y * factor;

        assertEquals(expectedX, res.x(), 1e-9);
        assertEquals(expectedY, res.y(), 1e-9);
    }

    @Test
    void apply_symmetry_shouldPreserveSignRelation() {
        SphericalVariation v = new SphericalVariation();

        double x = 0.3;
        double y = 0.3;
        double w = 1.0;

        Vec2 res = v.apply(x, y, w);
        assertEquals(res.x(), res.y(), 1e-9);
    }
}
