package Variation;

import academy.core.Variation.LinearVariation;
import academy.dto.Vec2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinearVariationTest {

    @Test
    void apply_shouldReturnSamePointScaledByWeight() {
        LinearVariation v = new LinearVariation();

        double x = 0.5;
        double y = -0.3;
        double w = 2.0;
        Vec2 res = v.apply(x, y, w);

        assertEquals(x * w, res.x(), 1e-9);
        assertEquals(y * w, res.y(), 1e-9);
    }
}
