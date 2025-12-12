package academy.dto;

/** Класс, для использования вектора */
public record Vec2(double x, double y) {

    /**
     * Геттер для x
     *
     * @return возвращает координату экс
     */
    @Override
    public double x() {
        return x;
    }

    /**
     * Геттер для у
     *
     * @return возвращает координату ихгрек
     */
    @Override
    public double y() {
        return y;
    }
}
