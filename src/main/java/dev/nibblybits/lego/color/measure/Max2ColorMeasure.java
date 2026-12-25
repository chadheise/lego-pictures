package dev.nibblybits.lego.color.measure;

import java.awt.Color;

public class Max2ColorMeasure implements ColorMeasure {

    @Override
    public double getDistance(Color color1, Color color2) {
        int red = color1.getRed();
        int green = color1.getGreen();
        int blue = color1.getBlue();

        double diffX;
        double diffY;

        // Ignore the weakest channel
        if (red <= green && red <= blue) {
            diffX = green - color2.getGreen();
            diffY = blue - color2.getBlue();
        } else if (green <= blue) {
            diffX = red - color2.getRed();
            diffY = blue - color2.getBlue();
        } else {
            diffX = red - color2.getRed();
            diffY = green - color2.getGreen();
        }

        return Math.sqrt(diffX * diffX + diffY * diffY);

    }

}
