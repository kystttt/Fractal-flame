package academy.core.Variation;

import academy.core.VariationType;
import academy.dto.Vec2;

/** Контракт функции для классов реализации разных вариаций */
public interface Variation {
    VariationType getType();

    Vec2 apply(double x, double y, double weight);
}
