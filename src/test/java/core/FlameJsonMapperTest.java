package core;

import academy.core.Flame.FlameJsonMapper;
import academy.dto.FlameFunction;
import academy.dto.RendererConfig;
import academy.dto.input.AffineParamsJsonConfig;
import academy.dto.input.FlameJsonConfig;
import academy.dto.input.FunctionJsonConfig;
import academy.dto.input.Size;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FlameJsonMapperTest {

    private final FlameJsonMapper mapper = new FlameJsonMapper();

    @Test
    void toRendererConfig_shouldMapBasicFields() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
            new Size(300, 200),
            5000L,
            "out.png",
            4,
            42.0,
            List.of(),
            List.of()
        );

        RendererConfig rc = mapper.toRendererConfig(jsonCfg);

        assertEquals(300, rc.width());
        assertEquals(200, rc.height());
        assertEquals(5000L, rc.iterations());
        assertEquals(42L, rc.seed());
        assertEquals(4, rc.threads());
    }

    @Test
    void toFlameFunctions_shouldCreateFunctionsWithCorrectTypesAndWeights() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
            new Size(300, 200),
            5000L,
            "out.png",
            1,
            1.0,
            List.of(
                new FunctionJsonConfig("linear", 0.7),
                new FunctionJsonConfig("swirl", 0.3)
            ),
            List.of(
                new AffineParamsJsonConfig(1,0,0,0,1,0),
                new AffineParamsJsonConfig(0.5,0,0,0,0.5,0)
            )
        );

        var functions = mapper.toFlameFunctions(jsonCfg);

        assertEquals(2, functions.size());

        FlameFunction f1 = functions.get(0);
        FlameFunction f2 = functions.get(1);

        assertEquals(0.7, f1.probabilityWeight());
        assertEquals(0.3, f2.probabilityWeight());
        assertEquals(1, f1.variations().size());
        assertEquals(1, f2.variations().size());
    }

    @Test
    void toFlameFunctions_shouldThrowIfSizesDoNotMatch() {
        FlameJsonConfig jsonCfg = new FlameJsonConfig(
            new Size(300, 200),
            5000L,
            "out.png",
            1,
            1.0,
            List.of(
                new FunctionJsonConfig("linear", 1.0)
            ),
            List.of()
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> mapper.toFlameFunctions(jsonCfg)
        );
    }
}
