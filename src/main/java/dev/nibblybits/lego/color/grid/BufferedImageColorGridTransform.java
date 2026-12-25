package dev.nibblybits.lego.color.grid;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.function.Function;

/**
 * Transforms a BufferedImage into a ColorGrid
 *
 */
public class BufferedImageColorGridTransform implements Function<BufferedImage, ColorGrid> {

    @Override
    public ColorGrid apply(final BufferedImage bufferedImage) {
        return new ColorGrid() {

            @Override
            public int getHeight() {
                return bufferedImage.getHeight();
            }

            @Override
            public int getWidth() {
                return bufferedImage.getWidth();
            }

            @Override
            public Color getColor(int x, int y) {
                return overWhite(new Color(bufferedImage.getRGB(x, y), true));
            }

        };
    }

    /* Shows transparent pixels as they would look on a white background */
    private static Color overWhite(Color color) {
        double alpha = color.getAlpha() / 255.0;
        double white = 255 * (1 - alpha);
        return new Color(
                (int) Math.round(color.getRed() * alpha + white),
                (int) Math.round(color.getGreen() * alpha + white),
                (int) Math.round(color.getBlue() * alpha + white));
    }

}
