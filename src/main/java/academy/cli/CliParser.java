package academy.cli;

import academy.dto.CliConfig;

public final class CliParser {

    private CliParser() {}

    public static CliConfig parse(String[] args) {
        Integer width = null;
        Integer height = null;
        Long iterations = null;
        Long seed = null;
        Integer threads = null;
        String outputPath = null;
        String functionsSpec = null;
        String affineSpec = null;
        String configPath = null;
        Double gamma = null;
        Boolean gammaCorrection = null;
        Integer symmetryLevel = null;

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            CliOption opt = CliOption.fromArg(arg);
            if (opt == null) {
                continue;
            }

            switch (opt) {
                case WIDTH -> width = Integer.parseInt(args[++i]);
                case HEIGHT -> height = Integer.parseInt(args[++i]);
                case ITERATIONS -> iterations = Long.parseLong(args[++i]);
                case SEED -> seed = Long.parseLong(args[++i]);
                case THREADS -> threads = Integer.parseInt(args[++i]);
                case OUTPUT -> outputPath = args[++i];
                case FUNCTIONS -> functionsSpec = args[++i];
                case AFFINE -> affineSpec = args[++i];
                case CONFIG -> configPath = args[++i];
                case GAMMA -> gamma = Double.parseDouble(args[++i]);
                case GAMMA_CORRECTION -> gammaCorrection = true;
                case SYMMETRY -> symmetryLevel = Integer.parseInt(args[++i]);
            }
        }

        return new CliConfig(
                width,
                height,
                iterations,
                seed,
                threads,
                outputPath,
                functionsSpec,
                affineSpec,
                configPath,
                gamma,
                gammaCorrection,
                symmetryLevel);
    }
}
