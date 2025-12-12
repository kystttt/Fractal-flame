package Variation;


import academy.core.Variation.SwirlVariation;
import academy.dto.Vec2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SwirlVariationTest {

    @Test
    void apply_shouldTransformPointAccordingToSwirlFormula() {
        SwirlVariation v = new SwirlVariation();
        double x = 0.5;
        double y = 0.2;
        double w = 1.0;
        Vec2 res = v.apply(x, y, w);
        double r2 = x * x + y * y;
        double sin = Math.sin(r2);
        double cos = Math.cos(r2);
        double expectedX = x * sin - y * cos;
        double expectedY = x * cos + y * sin;

        assertEquals(expectedX, res.x(), 1e-9);
        assertEquals(expectedY, res.y(), 1e-9);
    }
}

