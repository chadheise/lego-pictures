package dev.nibblybits.lego.color.merger;

import java.awt.*;
import java.util.Collection;

/* Combines colors into a single color by taking the average of the squared RGB values */
public class SquaredAverageColorMerger implements ColorMerger {

    @Override
    public Color apply(final Collection<Color> colors) {
        long redSum = 0;
        long greenSum = 0;
        long blueSum = 0;

        for (Color color : colors) {
            redSum += (color.getRed() * color.getRed());
            greenSum += (color.getGreen() * color.getGreen());
            blueSum += (color.getBlue() * color.getBlue());
        }

        long redAverage = redSum / colors.size();
        long greenAverage = greenSum / colors.size();
        long blueAverage = blueSum / colors.size();

        return new Color((int) Math.sqrt(redAverage), (int) Math.sqrt(greenAverage), (int) Math.sqrt(blueAverage));
    }

}
