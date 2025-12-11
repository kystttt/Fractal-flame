package academy.core.Variation;

import academy.dto.Vec2;
import academy.core.VariationType;

/**
 * Вариация закрутка
 */
public class SwirlVariation implements Variation {

    @Override
    public VariationType getType() {
        return VariationType.SWIRL;
    }

    @Override
    public Vec2 apply(double x, double y, double weight) {
        double r2 = x * x + y * y;
        double sin = Math.sin(r2);
        double cos = Math.cos(r2);

        double nx = x * sin - y * cos;
        double ny = x * cos + y * sin;

        return new Vec2(weight * nx, weight * ny);
    }
}
