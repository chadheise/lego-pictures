package io.chadheise.lego.color.transform;

import java.awt.Color;
import java.util.function.Function;

public class GreyscaleColorTransform implements Function<Color, Color> {

    @Override
    public Color apply(Color color) {
        int grey = (int) Math.round(.2126 * color.getRed() + .7152 * color.getGreen() + .0722 * color.getBlue());
        return new Color(grey, grey, grey);
    }
}
