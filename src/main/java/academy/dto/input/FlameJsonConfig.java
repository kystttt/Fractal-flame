package academy.dto.input;

import java.util.List;

/**
 * Корневой JSON-конфиг рендера
 *
 * @param size размер изображения
 * @param iteration_count количество итераций
 * @param output_path путь к файлу результата
 * @param threads количество потоков
 * @param seed seed для генератора случайных чисел
 * @param functions список вариаций
 * @param affine_params список аффинных параметров, по одному набору на функцию
 */
public record FlameJsonConfig(
        Size size,
        long iteration_count,
        String output_path,
        int threads,
        double seed,
        List<FunctionJsonConfig> functions,
        List<AffineParamsJsonConfig> affine_params,
        Boolean gamma_correction,
        Double gamma,
        Integer symmetry_level) {}
