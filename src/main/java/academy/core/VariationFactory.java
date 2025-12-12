package academy.core;

import academy.core.Variation.HorseshoeVariation;
import academy.core.Variation.LinearVariation;
import academy.core.Variation.SinusoidalVariation;
import academy.core.Variation.SphericalVariation;
import academy.core.Variation.SwirlVariation;
import academy.core.Variation.Variation;

/** Фабрика для вариации фрактального пламени */
public class VariationFactory {

    /**
     * Создает вариацию по указанному типу
     *
     * @param type тип вариации
     * @return возвращает созданный экземпляр
     */
    public Variation create(VariationType type) {
        return switch (type) {
            case LINEAR -> new LinearVariation();
            case SINUSOIDAL -> new SinusoidalVariation();
            case SPHERICAL -> new SphericalVariation();
            case SWIRL -> new SwirlVariation();
            case HORSESHOE -> new HorseshoeVariation();
        };
    }
}
