package dev.nibblybits.lego.color.measure;

import java.awt.Color;

/**
 * Euclidean distance with each channel weighted by how sensitive eyes are to it. The weights of red
 * and blue depend on how red the colors are. See
 * https://en.wikipedia.org/wiki/Color_difference#sRGB and http://www.compuphase.com/cmetric.htm
 * 
 * @author chadheise
 * 
 */
public class WeightedEuclideanColorMeasure implements ColorMeasure {

    @Override
    public double getDistance(Color color1, Color color2) {
        double redMean = (color1.getRed() + color2.getRed()) / 2.0;
        double r = color1.getRed() - color2.getRed();
        double g = color1.getGreen() - color2.getGreen();
        double b = color1.getBlue() - color2.getBlue();

        double redWeight = redMean < 128 ? 2 : 3;
        double greenWeight = 4;
        double blueWeight = redMean < 128 ? 3 : 2;

        return Math.sqrt(redWeight * r * r + greenWeight * g * g + blueWeight * b * b);
    }

}
