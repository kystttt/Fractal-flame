package academy.core.Flame;

import academy.core.Variation.Variation;
import academy.core.VariationFactory;
import academy.core.VariationType;
import academy.dto.ColorD;
import academy.dto.FlameFunction;
import academy.dto.RendererConfig;
import academy.dto.WeightedVariation;
import academy.dto.input.AffineParamsJsonConfig;
import academy.dto.input.FlameJsonConfig;
import academy.dto.input.FunctionJsonConfig;
import academy.dto.input.Size;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/** Маппер из JSON конфига во внутренние объекты */
public class FlameJsonMapper {

    private final VariationFactory variationFactory = new VariationFactory();

    /**
     * Строит конфигурацию рендера из JSON-конфига
     *
     * @param jsonCfg JSON конфиг
     * @return объект готовый для передачи в FlameRenderer
     */
    public RendererConfig toRendererConfig(FlameJsonConfig jsonCfg) {
        Size size = jsonCfg.size();
        long seed = Math.round(jsonCfg.seed());
        boolean gammaCorrection = jsonCfg.gamma_correction() != null ? jsonCfg.gamma_correction() : true;
        double gamma = jsonCfg.gamma() != null ? jsonCfg.gamma() : 2.2;

        int symmetry = jsonCfg.symmetry_level() != null ? jsonCfg.symmetry_level() : 1;
        return new RendererConfig(
                size.width(),
                size.height(),
                jsonCfg.iteration_count(),
                seed,
                jsonCfg.threads(),
                gamma,
                gammaCorrection,
                symmetry,
                -1.5,
                1.5,
                -1.0,
                1.0);
    }

    /**
     * Преобразует список фукнций и аффиных параметров из JSON
     *
     * @param jsonCfg JSON файл
     * @return спсиок функций, готовый к использованию
     */
    public List<FlameFunction> toFlameFunctions(FlameJsonConfig jsonCfg) {
        List<FunctionJsonConfig> funcsJson = jsonCfg.functions();
        List<AffineParamsJsonConfig> affines = jsonCfg.affine_params();

        if (funcsJson.size() != affines.size()) {
            throw new IllegalArgumentException("functions.size != affine_params.size");
        }

        List<FlameFunction> result = new ArrayList<>();

        for (int i = 0; i < funcsJson.size(); i++) {
            FunctionJsonConfig fcfg = funcsJson.get(i);
            AffineParamsJsonConfig aff = affines.get(i);
            VariationType type = VariationType.valueOf(fcfg.name().toUpperCase());
            Variation variation = variationFactory.create(type);
            List<WeightedVariation> vars = List.of(new WeightedVariation(variation, fcfg.weight()));
            ColorD color =
                    switch (type) {
                        case SWIRL -> ColorD.fromAwt(new Color(0, 255, 220));
                        case HORSESHOE -> ColorD.fromAwt(new Color(255, 60, 200));
                        case SPHERICAL -> ColorD.fromAwt(new Color(80, 200, 255));
                        case SINUSOIDAL -> ColorD.fromAwt(new Color(180, 255, 100));
                        case LINEAR -> ColorD.fromAwt(new Color(255, 255, 255));
                    };

            double probabilityWeight = fcfg.weight();

            FlameFunction func = new FlameFunction(
                    aff.a(), aff.b(), aff.c(), aff.d(), aff.e(), aff.f(), probabilityWeight, color, vars);

            result.add(func);
        }

        return result;
    }
}
