package core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.dto.CliConfig;
import academy.dto.RendererConfig;
import academy.utils.RendererConfigOverrides;
import org.junit.jupiter.api.Test;

class RendererConfigOverridesTest {

    @Test
    void apply_noOverrides_returnsBaseConfig() {
        RendererConfig base = new RendererConfig(800, 600, 10_000L, 42L, 4, 2.6, true, 1, -1.5, 1.5, -1.0, 1.0);

        CliConfig cli = new CliConfig(null, null, null, null, null, null, null, null, null, null, null, null);

        RendererConfig result = RendererConfigOverrides.apply(base, cli);

        assertEquals(base.width(), result.width());
        assertEquals(base.height(), result.height());
        assertEquals(base.iterations(), result.iterations());
        assertEquals(base.seed(), result.seed());
        assertEquals(base.threads(), result.threads());
        assertEquals(base.gamma(), result.gamma());
        assertEquals(base.gammaCorrection(), result.gammaCorrection());
        assertEquals(base.symmetryLevel(), result.symmetryLevel());
    }

    @Test
    void apply_withOverrides_overridesOnlySpecifiedFields() {
        RendererConfig base = new RendererConfig(800, 600, 10_000L, 42L, 4, 2.6, true, 1, -1.5, 1.5, -1.0, 1.0);

        CliConfig cli = new CliConfig(1024, null, 20_000L, 99L, 8, null, null, null, null, 3.0, Boolean.FALSE, 5);

        RendererConfig result = RendererConfigOverrides.apply(base, cli);

        assertEquals(1024, result.width());
        assertEquals(base.height(), result.height());
        assertEquals(20_000L, result.iterations());
        assertEquals(99L, result.seed());
        assertEquals(8, result.threads());
        assertEquals(3.0, result.gamma());
        assertEquals(false, result.gammaCorrection());
        assertEquals(5, result.symmetryLevel());

        assertEquals(base.minX(), result.minX());
        assertEquals(base.maxX(), result.maxX());
        assertEquals(base.minY(), result.minY());
        assertEquals(base.maxY(), result.maxY());
    }
}
