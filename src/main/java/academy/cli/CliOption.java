package academy.cli;

import java.util.HashMap;
import java.util.Map;

/** Перечень поддерживаемых опций */
public enum CliOption {
    WIDTH("-w", "--width"),
    HEIGHT("-h", "--height"),
    ITERATIONS("-i", "--iterations"),
    SEED("--seed", "--seed"),
    THREADS("-t", "--threads"),
    OUTPUT("-o", "--output"),
    FUNCTIONS("-f", "--functions"),
    AFFINE("-a", "--affine"),
    CONFIG("--config", "--config"),
    GAMMA("--gamma", "--gamma"),
    GAMMA_CORRECTION("-g", "--gamma-correction"),
    SYMMETRY("-s", "--symmetry-level");

    private final String shortName;
    private final String longName;

    CliOption(String shortName, String longName) {
        this.shortName = shortName;
        this.longName = longName;
    }

    private static final Map<String, CliOption> BY_NAME = new HashMap<>();

    static {
        for (CliOption opt : values()) {
            if (opt.shortName != null) BY_NAME.put(opt.shortName, opt);
            if (opt.longName != null) BY_NAME.put(opt.longName, opt);
        }
    }

    /** Возвращает enum по строковому флагу */
    public static CliOption fromArg(String arg) {
        return BY_NAME.get(arg);
    }
}
