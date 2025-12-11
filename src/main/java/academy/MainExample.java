package academy;

import academy.dto.ColorD;
import academy.dto.FlameFunction;
import academy.core.Flame.FlameRenderer;
import academy.dto.RendererConfig;
import academy.core.VariationFactory;
import academy.core.VariationType;
import academy.dto.WeightedVariation;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MainExample {
    public static void main(String[] args) throws Exception {
        RendererConfig cfg = new RendererConfig(
            1920, 1080,
            1_000_000_000L,
            12L,
            8,
            2.2,
            -1.5, 1.5,
            -1.0, 1.0
        );

        VariationFactory varFactory = new VariationFactory();
        List<FlameFunction> funcs = new ArrayList<>();

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.HORSESHOE), 0.5));
            ColorD col = ColorD.fromAwt(new Color(100, 245, 120));
            funcs.add(new FlameFunction(
                0.6, 0.2, 0.1,
                -0.2, 0.6, -0.1,
                1.0,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.LINEAR), 0.4));
            vars.add(new WeightedVariation(varFactory.create(VariationType.SINUSOIDAL), 0.9));
            ColorD col = ColorD.fromAwt(new Color(255, 255, 0));
            funcs.add(new FlameFunction(
                0.4, -0.3, -0.2,
                0.3, 0.4, 0.1,
                0.9,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.SPHERICAL), 0.4));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                0.4, -0.1, -0.3,
                0.1, 0.4, 0.2,
                0.9,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.HORSESHOE), 0.8));
            vars.add(new WeightedVariation(varFactory.create(VariationType.LINEAR), 0.2));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                -0.4, 0.0, 0.3,
                0.0, -0.4, 0.0,
                0.7,
                col,
                vars
            ));
        }

        {
            List<WeightedVariation> vars = new ArrayList<>();
            vars.add(new WeightedVariation(varFactory.create(VariationType.SINUSOIDAL), 0.6));
            vars.add(new WeightedVariation(varFactory.create(VariationType.SPHERICAL), 0.1));
            vars.add(new WeightedVariation(varFactory.create(VariationType.SWIRL), 0.8));
            vars.add(new WeightedVariation(varFactory.create(VariationType.HORSESHOE), 0.2));
            ColorD col = ColorD.fromAwt(new Color(0, 255, 220));
            funcs.add(new FlameFunction(
                0.2, 0.3, -0.2,
                -0.3, 0.2, 0.1,
                0.6,
                col,
                vars
            ));
        }

        FlameRenderer renderer = new FlameRenderer(cfg, funcs);
        BufferedImage img = renderer.renderMulti();

        ImageIO.write(img, "png", new File("flame.png"));
        System.out.println("Done: flame.png");
    }
}
