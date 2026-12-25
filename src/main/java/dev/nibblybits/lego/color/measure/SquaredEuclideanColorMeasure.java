package dev.nibblybits.lego.color.measure;

import java.awt.*;

/* Measures the Euclidean distance between the squared RGB values of 2 colors */
public class SquaredEuclideanColorMeasure implements ColorMeasure {
    @Override
    public double getDistance(Color color1, Color color2) {
        double diffRed = (color1.getRed() * color1.getRed()) - (color2.getRed() * color2.getRed());
        double diffBlue = (color1.getBlue() * color1.getBlue()) - (color2.getBlue() * color2.getBlue());
        double diffGreen = (color1.getGreen() * color1.getGreen()) - (color2.getGreen() * color2.getGreen());
        return Math.sqrt(diffRed * diffRed + diffBlue * diffBlue + diffGreen * diffGreen);
    }
}
