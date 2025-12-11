package academy.dto;

import java.awt.Color;

/**
 * Цвет в формет RGB
 * @param r компонент красного цвета
 * @param g компонент зелёного цвета
 * @param b компонент синего цвета
 */
public record ColorD(
    double r,
    double g,
    double b
) {

    public static ColorD fromAwt(Color c) {
        return new ColorD(
            c.getRed() / 255.0,
            c.getGreen() / 255.0,
            c.getBlue() / 255.0
        );
    }

    public static ColorD mix(ColorD a, ColorD b) {
        return new ColorD(
            0.5 * (a.r + b.r),
            0.5 * (a.g + b.g),
            0.5 * (a.b + b.b)
        );
    }
}
