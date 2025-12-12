package academy.dto;

import academy.core.Variation.Variation;
import java.util.List;

/**
 * Описывает одну функцию пламени
 *
 * @param a коэффициент аффинного преобразования по x
 * @param b коэффициент аффинного преобразования по x
 * @param c сдвиг по x в аффинном преобразовании
 * @param d коэффициент аффинного преобразования по y
 * @param e коэффициент аффинного преобразования по y
 * @param f сдвиг по y в аффинном преобразовании
 * @param probabilityWeight вероятность выбора этой функции при итерациях
 * @param color базовый цвет, связанный с этой функцией
 * @param variations писок взвешенных нелинейных вариаций, применяемых после аффинного шага
 */
public record FlameFunction(
        double a,
        double b,
        double c,
        double d,
        double e,
        double f,
        double probabilityWeight,
        ColorD color,
        List<WeightedVariation> variations) {

    public Vec2 apply(Vec2 p) {
        double X = a * p.x() + b * p.y() + c;
        double Y = d * p.x() + e * p.y() + f;

        double vx = 0.0;
        double vy = 0.0;

        for (WeightedVariation wv : variations) {
            Variation v = wv.variation();
            double w = wv.weight();
            Vec2 t = v.apply(X, Y, w);
            vx += t.x();
            vy += t.y();
        }

        return new Vec2(vx, vy);
    }
}
