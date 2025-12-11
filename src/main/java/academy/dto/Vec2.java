package academy.dto;

/**
 * Класс, для использования вектора
 */
public record Vec2(
    double x,
    double y
) {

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

    /**
     * Считает сумму векторов покоординатно
     *
     * @param vec второй вектор
     * @return возвращает вектор, который является результатом сложения двух других
     */
    public Vec2 add(Vec2 vec) {
        return new Vec2(this.x + vec.x(), this.y + vec.y());
    }

    /**
     * Умножает вектор на скаляр
     *
     * @param k скаляр, на который мы умножаем
     * @return возвращает вектор, который является результатом вектора на скаляр
     */
    public Vec2 mul(double k) {
        return new Vec2(this.x * k, this.y * k);
    }
}
