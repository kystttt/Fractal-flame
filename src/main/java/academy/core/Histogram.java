package academy.core;

import academy.dto.ColorD;

/** Гистограмма для накопления результата рендера фрактального пламени */
public class Histogram {
    private final int width;
    private final int height;

    private final double[][] hits;
    private final double[][] r;
    private final double[][] g;
    private final double[][] b;

    public Histogram(int width, int height) {
        this.width = width;
        this.height = height;
        this.hits = new double[width][height];
        this.r = new double[width][height];
        this.g = new double[width][height];
        this.b = new double[width][height];
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public double[][] getHits() {
        return hits;
    }

    public double[][] getR() {
        return r;
    }

    public double[][] getG() {
        return g;
    }

    public double[][] getB() {
        return b;
    }

    public void addSample(int x, int y, ColorD color) {
        if (x < 0 || x >= width || y < 0 || y >= height) return;

        hits[x][y] += 1.0;
        double k = 0.5;
        r[x][y] = (1 - k) * r[x][y] + k * color.r();
        g[x][y] = (1 - k) * g[x][y] + k * color.b();
        b[x][y] = (1 - k) * b[x][y] + k * color.b();
    }

    /**
     * Сливает другую гистограмму того же размера в текущую
     *
     * @param other другая гистограмма
     */
    public void merge(Histogram other) {
        if (other.width != width || other.height != height) {
            throw new IllegalArgumentException("Histogram size mismatch");
        }
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                double h1 = this.hits[x][y];
                double h2 = other.hits[x][y];
                double sum = h1 + h2;
                if (sum == 0) continue;

                this.hits[x][y] = sum;
                this.r[x][y] = (this.r[x][y] * h1 + other.r[x][y] * h2) / sum;
                this.g[x][y] = (this.g[x][y] * h1 + other.g[x][y] * h2) / sum;
                this.b[x][y] = (this.b[x][y] * h1 + other.b[x][y] * h2) / sum;
            }
        }
    }
}
