package academy.core;

import java.awt.image.BufferedImage;

/** Преобразует гистограмму фрактального пламени в изображение */
public class HistogramToImageConverter {
    private final double gamma;
    private final boolean gammaCorrection;

    public HistogramToImageConverter(double gamma, boolean gammaCorrection) {
        this.gamma = gamma;
        this.gammaCorrection = gammaCorrection;
    }

    public BufferedImage convert(Histogram hist) {
        int w = hist.getWidth();
        int h = hist.getHeight();
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);

        double[][] hits = hist.getHits();
        double[][] r = hist.getR();
        double[][] g = hist.getG();
        double[][] b = hist.getB();

        double maxHits = 0.0;
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                if (hits[x][y] > maxHits) maxHits = hits[x][y];
            }
        }
        if (maxHits <= 0) maxHits = 1.0;

        double invLogMax = 1.0 / Math.log(maxHits);
        double invGamma = 1.0 / gamma;

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                double hxy = hits[x][y];
                if (hxy <= 0) {
                    img.setRGB(x, y, 0);
                    continue;
                }

                double alpha = Math.log(hxy) * invLogMax;
                if (alpha < 0) alpha = 0;
                if (alpha > 1) alpha = 1;
                double k = gammaCorrection ? Math.pow(alpha, invGamma) : alpha;

                double rr = r[x][y] * k;
                double gg = g[x][y] * k;
                double bb = b[x][y] * k;

                int ir = clampToByte(rr * 255.0);
                int ig = clampToByte(gg * 255.0);
                int ib = clampToByte(bb * 255.0);

                int rgb = (ir << 16) | (ig << 8) | ib;
                img.setRGB(x, y, rgb);
            }
        }

        return img;
    }

    private int clampToByte(double v) {
        if (v < 0) return 0;
        if (v > 255) return 255;
        return (int) v;
    }
}
