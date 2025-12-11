package academy.core.Variation;

import academy.dto.Vec2;
import academy.core.VariationType;

/**
 * Вариация подкова
 */
public class HorseshoeVariation implements Variation {

    @Override
    public VariationType getType() {
        return VariationType.HORSESHOE;
    }

    @Override
    public Vec2 apply(double x, double y, double weight) {
        double r = Math.sqrt(x * x + y * y);
        if (r < 1e-12) r = 1e-12;

        double nx = (x - y) / r;
        double ny = (x + y) / r;

        return new Vec2(weight * nx, weight * ny);
    }
}
