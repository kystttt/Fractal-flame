package academy.cli;

import java.util.HashMap;
import java.util.Map;

/**
 * Перечень поддерживаемых опций
 */
public enum CliOption {
    WIDTH("-w", "--width"),
    HEIGHT("-h", "--height"),
    ITERATIONS("-i", "--iteration-count"),
    SEED(null, "--seed"),
    THREADS("-t", "--threads"),
    OUTPUT("-o", "--output-path"),
    FUNCTIONS("-f", "--functions"),
    AFFINE("-ap", "--affine-params"),
    CONFIG(null, "--config"),
    GAMMA("-g", "--gamma");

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

    /**
     * Возвращает enum по строковому флагу
     */
    public static CliOption fromArg(String arg) {
        return BY_NAME.get(arg);
    }
}
