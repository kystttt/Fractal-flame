package academy.cli;

import academy.core.Variation.Variation;
import academy.core.VariationFactory;
import academy.dto.CliFunctionSpec;
import academy.dto.ColorD;
import academy.dto.FlameFunction;
import academy.dto.WeightedVariation;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Создаёт FlameFunction из спецификаций, полученных из CLI
 */
public final class CliFunctionsFactory {

    private CliFunctionsFactory() { }

    public static List<FlameFunction> fromSpecs(
        List<CliFunctionSpec> specs,
        VariationFactory factory
    ) {
        List<FlameFunction> result = new ArrayList<>();
        for (CliFunctionSpec spec : specs) {
            Variation v = factory.create(spec.type());
            List<WeightedVariation> vars = List.of(new WeightedVariation(v, 1.0));

            ColorD color = colorForType(spec.type());

            double[] a = spec.affine();

            result.add(new FlameFunction(
                a[0], a[1], a[2],
                a[3], a[4], a[5],
                spec.probability(),
                color,
                vars
            ));
        }
        return result;
    }

    private static ColorD colorForType(academy.core.VariationType type) {
        return switch (type) {
            case SWIRL      -> ColorD.fromAwt(new Color(0, 255, 220));
            case HORSESHOE  -> ColorD.fromAwt(new Color(255, 60, 200));
            case SPHERICAL  -> ColorD.fromAwt(new Color(80, 200, 255));
            case SINUSOIDAL -> ColorD.fromAwt(new Color(180, 255, 100));
            case LINEAR     -> ColorD.fromAwt(new Color(255, 255, 255));
        };
    }
}
