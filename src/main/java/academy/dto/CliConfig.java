package academy.dto;

/** Конфигурация полученная из cmd */
public record CliConfig(
        Integer width,
        Integer height,
        Long iterations,
        Long seed,
        Integer threads,
        String outputPath,
        String functionsSpec,
        String affineSpec,
        String configPath,
        Double gamma,
        Boolean gammaCorrection,
        Integer symmetryLevel) {
    public boolean hasOverrides() {
        return width != null
                || height != null
                || iterations != null
                || seed != null
                || threads != null
                || outputPath != null
                || functionsSpec != null
                || affineSpec != null
                || configPath != null
                || gamma != null
                || gammaCorrection != null
                || symmetryLevel != null;
    }
}
