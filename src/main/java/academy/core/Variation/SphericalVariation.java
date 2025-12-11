package academy.core.Variation;

import academy.dto.Vec2;
import academy.core.VariationType;

/**
 * Сфеерическая вариация
 */
public class SphericalVariation implements Variation {

    @Override
    public VariationType getType() {
        return VariationType.SPHERICAL;
    }

    @Override
    public Vec2 apply(double x, double y, double weight) {
        double r2 = x * x + y * y;
        if (r2 < 1e-12) r2 = 1e-12;
        return new Vec2(
            weight * x / r2,
            weight * y / r2
        );
    }
}
