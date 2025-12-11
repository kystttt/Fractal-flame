package academy.core.Variation;

import academy.dto.Vec2;
import academy.core.VariationType;

/**
 * Контракт функции для классов реализации разных вариаций
 */
public interface Variation {
    VariationType getType();
    Vec2 apply(double x, double y, double weight);
}
