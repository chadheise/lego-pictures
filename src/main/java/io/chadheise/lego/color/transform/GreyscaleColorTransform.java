package io.chadheise.lego.color.transform;

import java.awt.Color;
import java.util.function.Function;

import io.chadheise.lego.color.space.ColorLab;
import io.chadheise.lego.color.space.LabToXYZ;
import io.chadheise.lego.color.space.RGBToXYZ;
import io.chadheise.lego.color.space.XYZToLab;
import io.chadheise.lego.color.space.XYZToRGB;

/* Converts a color to the grey that looks equally bright, by keeping its lightness and dropping the
   rest. See https://en.wikipedia.org/wiki/Grayscale */
public class GreyscaleColorTransform implements Function<Color, Color> {

    @Override
    public Color apply(Color color) {
        ColorLab lab = new RGBToXYZ().andThen(new XYZToLab()).apply(color);
        return new LabToXYZ().andThen(new XYZToRGB()).apply(new ColorLab(lab.getL(), 0, 0));
    }

}
