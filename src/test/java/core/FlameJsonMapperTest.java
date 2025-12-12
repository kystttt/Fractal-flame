package core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.core.Flame.FlameJsonMapper;
import academy.core.VariationType;
import academy.dto.FlameFunction;
import academy.dto.RendererConfig;
import academy.dto.WeightedVariation;
import academy.dto.input.AffineParamsJsonConfig;
import academy.dto.input.FlameJsonConfig;
import academy.dto.input.FunctionJsonConfig;
import academy.dto.input.Size;
import java.util.List;
import org.junit.jupiter.api.Test;

class FlameJsonMapperTest {

    private final FlameJsonMapper mapper = new FlameJsonMapper();

    @Test
    void toRendererConfig_shouldMapBasicFieldsAndDefaults() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
                new Size(300, 200), 5000L, "out.png", 4, 42.0, List.of(), List.of(), null, null, null);

        RendererConfig rc = mapper.toRendererConfig(jsonCfg);

        assertEquals(300, rc.width());
        assertEquals(200, rc.height());
        assertEquals(5000L, rc.iterations());
        assertEquals(42L, rc.seed());
        assertEquals(4, rc.threads());

        assertEquals(2.2, rc.gamma(), 1e-9);
        assertTrue(rc.gammaCorrection());
        assertEquals(1, rc.symmetryLevel());

        assertEquals(-1.5, rc.minX(), 1e-9);
        assertEquals(1.5, rc.maxX(), 1e-9);
        assertEquals(-1.0, rc.minY(), 1e-9);
        assertEquals(1.0, rc.maxY(), 1e-9);
    }

    @Test
    void toRendererConfig_shouldRespectGammaCorrectionAndSymmetryFromJson() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
                new Size(100, 100), 1000L, "out2.png", 2, 7.0, List.of(), List.of(), Boolean.FALSE, 3.5, 4);

        RendererConfig rc = mapper.toRendererConfig(jsonCfg);

        assertEquals(100, rc.width());
        assertEquals(100, rc.height());
        assertEquals(1000L, rc.iterations());
        assertEquals(7L, rc.seed());
        assertEquals(2, rc.threads());

        assertEquals(3.5, rc.gamma(), 1e-9);
        assertFalse(rc.gammaCorrection());
        assertEquals(4, rc.symmetryLevel());
    }

    @Test
    void toFlameFunctions_shouldCreateFunctionsWithCorrectTypesWeightsAndAffine() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
                new Size(300, 200),
                5000L,
                "out.png",
                1,
                1.0,
                List.of(new FunctionJsonConfig("linear", 0.7), new FunctionJsonConfig("swirl", 0.3)),
                List.of(
                        new AffineParamsJsonConfig(1.0, 0.0, 0.0, 0.0, 1.0, 0.0),
                        new AffineParamsJsonConfig(0.5, 0.1, -0.2, -0.1, 0.5, 0.3)),
                null,
                null,
                null);

        List<FlameFunction> functions = mapper.toFlameFunctions(jsonCfg);

        assertEquals(2, functions.size());

        FlameFunction f1 = functions.get(0);
        FlameFunction f2 = functions.get(1);

        assertEquals(0.7, f1.probabilityWeight(), 1e-9);
        assertEquals(0.3, f2.probabilityWeight(), 1e-9);

        assertEquals(1, f1.variations().size());
        assertEquals(1, f2.variations().size());
        WeightedVariation wv1 = f1.variations().get(0);
        WeightedVariation wv2 = f2.variations().get(0);
        assertEquals(VariationType.LINEAR, wv1.variation().getType());
        assertEquals(VariationType.SWIRL, wv2.variation().getType());

        assertEquals(1.0, f1.a(), 1e-9);
        assertEquals(0.0, f1.b(), 1e-9);
        assertEquals(0.0, f1.c(), 1e-9);
        assertEquals(0.0, f1.d(), 1e-9);
        assertEquals(1.0, f1.e(), 1e-9);
        assertEquals(0.0, f1.f(), 1e-9);

        assertEquals(0.5, f2.a(), 1e-9);
        assertEquals(0.1, f2.b(), 1e-9);
        assertEquals(-0.2, f2.c(), 1e-9);
        assertEquals(-0.1, f2.d(), 1e-9);
        assertEquals(0.5, f2.e(), 1e-9);
        assertEquals(0.3, f2.f(), 1e-9);
    }

    @Test
    void toFlameFunctions_shouldThrowIfSizesDoNotMatch() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
                new Size(300, 200),
                5000L,
                "out.png",
                1,
                1.0,
                List.of(new FunctionJsonConfig("linear", 1.0)),
                List.of(),
                null,
                null,
                null);

        assertThrows(IllegalArgumentException.class, () -> mapper.toFlameFunctions(jsonCfg));
    }
}
