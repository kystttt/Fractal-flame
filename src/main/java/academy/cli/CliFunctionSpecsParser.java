package academy.cli;

import academy.core.VariationType;
import academy.dto.CliFunctionSpec;
import java.util.ArrayList;
import java.util.List;

/**
 * Парсит строковые параметры CLI в список спецификаций функций
 */
public final class CliFunctionSpecsParser {

    private CliFunctionSpecsParser() { }

    public static List<CliFunctionSpec> parse(String functionsSpec, String affineSpec) {
        if (functionsSpec == null || functionsSpec.isBlank()) {
            return List.of();
        }

        List<VariationType> types = new ArrayList<>();
        List<Double> weights = new ArrayList<>();

        String[] funcParts = functionsSpec.split(",");
        for (String p : funcParts) {
            String[] nv = p.split(":");
            if (nv.length != 2) continue;
            String name = nv[0].trim();
            double w = Double.parseDouble(nv[1].trim());
            VariationType type = VariationType.valueOf(name.toUpperCase());
            types.add(type);
            weights.add(w);
        }

        List<double[]> affines = parseAffineSpec(affineSpec, types.size());

        List<CliFunctionSpec> specs = new ArrayList<>();
        for (int i = 0; i < types.size(); i++) {
            specs.add(new CliFunctionSpec(
                types.get(i),
                weights.get(i),
                affines.get(i)
            ));
        }
        return specs;
    }

    /** Парсим строку, если нет или меньше наборов – генерим дефолтные */
    private static List<double[]> parseAffineSpec(String affineSpec, int count) {
        List<double[]> result = new ArrayList<>();

        if (affineSpec != null && !affineSpec.isBlank()) {
            String[] groups = affineSpec.split("/");
            for (String g : groups) {
                String[] vals = g.split(",");
                if (vals.length != 6) continue;
                double[] arr = new double[6];
                for (int i = 0; i < 6; i++) {
                    arr[i] = Double.parseDouble(vals[i].trim());
                }
                result.add(arr);
            }
        }

        while (result.size() < count) {
            result.add(new double[]{0.6, 0.0, 0.0, 0.0, 0.6, 0.0});
        }

        return result;
    }
}
