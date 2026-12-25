package dev.nibblybits.lego.color.space;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class XYZToRGBTest {

    @Test
    public void reversesTheConversionToLab() {
        for (int r = 0; r <= 255; r += 15) {
            for (int g = 0; g <= 255; g += 15) {
                for (int b = 0; b <= 255; b += 15) {
                    Color color = new Color(r, g, b);
                    ColorXYZ xyz = new RGBToXYZ().apply(color);
                    assertEquals(color, new XYZToRGB().apply(xyz));
                    assertEquals(color, new XYZToLab().andThen(new LabToXYZ()).andThen(new XYZToRGB()).apply(xyz));
                }
            }
        }
    }

    @Test
    public void limitsColorsOutsideTheRgbRange() {
        assertEquals(Color.WHITE, new XYZToRGB().apply(new ColorXYZ(2, 2, 2)));
        assertEquals(Color.BLACK, new XYZToRGB().apply(new ColorXYZ(-1, -1, -1)));
    }
}
