package academy.dto;

/**
 * Конфигурация рендера фрактального пламени
 *
 * @param width ширина изображения, которое будет в результате
 * @param height высота изображения, которое будет в результате
 * @param iterations количество итераций
 * @param seed начальное значение для генератора случайных чисел
 * @param threads количество потоков, используемых при рендере
 * @param gamma параметр гамма-коррекции
 * @param minX левая граница окна
 * @param maxX правая граница окна
 * @param minY нижняя граница окна
 * @param maxY верхняя граница окна
 */
public record RendererConfig(
        int width,
        int height,
        long iterations,
        long seed,
        int threads,
        double gamma,
        boolean gammaCorrection,
        int symmetryLevel,
        double minX,
        double maxX,
        double minY,
        double maxY) {}
