package academy;

import academy.core.VariationFactory;
import academy.core.VariationType;
import academy.dto.ColorD;
import academy.dto.FlameFunction;
import academy.dto.RendererConfig;
import academy.dto.WeightedVariation;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Набор дефолтных параметров рендера и функций, используемых
 * при запуске без JSON и без CLI-переопределений
 */
public final class DefaultPresets {

    private DefaultPresets() { }

    public static RendererConfig defaultRendererConfig() {
        return new RendererConfig(
            1920, 1080,
            2_500L,
            5L,
            1,
            2.2,
            -1.5, 1.5,
            -1.0, 1.0
        );
    }

    public static List<FlameFunction> defaultFunctions(VariationFactory varFactory) {
        List<FlameFunction> funcs = new ArrayList<>();

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.SWIRL), 0.8));
            vars.add(new WeightedVariation(varFactory.create(VariationType.LINEAR), 0.2));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                0.6, 0.2, 0.1,
                -0.2, 0.6, -0.1,
                1.0,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.SPHERICAL), 0.4));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                0.4, -0.1, -0.3,
                0.1, 0.4, 0.2,
                0.9,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.HORSESHOE), 0.8));
            vars.add(new WeightedVariation(varFactory.create(VariationType.LINEAR), 0.2));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                -0.4, 0.0, 0.3,
                0.0, -0.4, 0.0,
                0.7,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.SINUSOIDAL), 0.6));
            vars.add(new WeightedVariation(varFactory.create(VariationType.SPHERICAL), 0.1));
            vars.add(new WeightedVariation(varFactory.create(VariationType.SWIRL), 0.8));
            vars.add(new WeightedVariation(varFactory.create(VariationType.HORSESHOE), 0.2));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                0.2, 0.3, -0.2,
                -0.3, 0.2, 0.1,
                0.6,
                col,
                vars
            ));
        }

        return funcs;
    }
}
