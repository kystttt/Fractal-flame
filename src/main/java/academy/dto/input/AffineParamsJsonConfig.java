package academy.dto.input;

/**
 * Аффинные параметры одной функции из JSON
 *
 * @param a коэффициент аффинного преобразования
 * @param b коэффициент аффинного преобразования
 * @param c сдвиг по X
 * @param d коэффициент аффинного преобразования
 * @param e коэффициент аффинного преобразования
 * @param f сдвиг по Y
 */
public record AffineParamsJsonConfig(
    double a,
    double b,
    double c,
    double d,
    double e,
    double f
) { }
