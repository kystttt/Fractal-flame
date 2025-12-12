package academy.utils;

import academy.dto.CliConfig;
import academy.dto.RendererConfig;

/** Применяет переопределения из CLI к базовой конфигурации рендера */
public final class RendererConfigOverrides {

    private RendererConfigOverrides() {}

    public static RendererConfig apply(RendererConfig base, CliConfig cli) {
        if (!cli.hasOverrides()) {
            return base;
        }

        return new RendererConfig(
                cli.width() != null ? cli.width() : base.width(),
                cli.height() != null ? cli.height() : base.height(),
                cli.iterations() != null ? cli.iterations() : base.iterations(),
                cli.seed() != null ? cli.seed() : base.seed(),
                cli.threads() != null ? cli.threads() : base.threads(),
                cli.gamma() != null ? cli.gamma() : base.gamma(),
                cli.gammaCorrection() != null ? cli.gammaCorrection() : base.gammaCorrection(),
                cli.symmetryLevel() != null ? cli.symmetryLevel() : base.symmetryLevel(),
                base.minX(),
                base.maxX(),
                base.minY(),
                base.maxY());
    }
}
