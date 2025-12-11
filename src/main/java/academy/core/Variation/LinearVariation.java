package academy.core.Variation;

import academy.dto.Vec2;
import academy.core.VariationType;

/**
 * Линейная вариация
 */
public class LinearVariation implements Variation {

    @Override
    public VariationType getType() {
        return VariationType.LINEAR;
    }

    @Override
    public Vec2 apply(double x, double y, double weight) {
        return new Vec2(weight * x, weight * y);
    }
}
