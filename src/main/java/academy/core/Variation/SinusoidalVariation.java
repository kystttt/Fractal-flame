package academy.core.Variation;

import academy.core.VariationType;
import academy.dto.Vec2;

/** Синусоидная вариация */
public class SinusoidalVariation implements Variation {

    @Override
    public VariationType getType() {
        return VariationType.SINUSOIDAL;
    }

    @Override
    public Vec2 apply(double x, double y, double weight) {
        return new Vec2(weight * Math.sin(x), weight * Math.sin(y));
    }
}
