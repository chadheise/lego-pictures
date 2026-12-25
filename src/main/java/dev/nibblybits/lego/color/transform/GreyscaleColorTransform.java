package dev.nibblybits.lego.color.transform;

import java.awt.Color;
import java.util.function.Function;

import dev.nibblybits.lego.color.space.ColorLab;
import dev.nibblybits.lego.color.space.LabToXYZ;
import dev.nibblybits.lego.color.space.RGBToXYZ;
import dev.nibblybits.lego.color.space.XYZToLab;
import dev.nibblybits.lego.color.space.XYZToRGB;

/* Converts a color to the grey that looks equally bright, by keeping its lightness and dropping the
   rest. See https://en.wikipedia.org/wiki/Grayscale */
public class GreyscaleColorTransform implements Function<Color, Color> {

    @Override
    public Color apply(Color color) {
        ColorLab lab = new RGBToXYZ().andThen(new XYZToLab()).apply(color);
        return new LabToXYZ().andThen(new XYZToRGB()).apply(new ColorLab(lab.getL(), 0, 0));
    }

}
