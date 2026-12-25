package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import dev.nibblybits.lego.color.grid.MutableColorGridImpl;
import dev.nibblybits.lego.color.palette.FixedColorPalette;

import org.junit.Test;

public class RecenteredColorMeasureTest {

    @Test
    public void passesTheImageColorToTheWrappedMeasureFirst() {
        Color imageColor1 = new Color(100, 0, 0);
        Color imageColor2 = new Color(200, 0, 0);
        Color paletteColor = new Color(210, 0, 0);
        MutableColorGridImpl grid = new MutableColorGridImpl(2, 1);
        grid.setColor(imageColor1, 0, 0);
        grid.setColor(imageColor2, 1, 0);

        // Doubles the red of the image color, so 100 is the closest to 210
        ColorMeasure asymmetric = (image, palette) -> Math.abs(image.getRed() * 2 - palette.getRed());
        ColorMeasure measure = new RecenteredColorMeasure(
                new FixedColorPalette.Builder().withColor(paletteColor).build(), grid, asymmetric);

        // Distance from the image color to the stand-in for the palette color, 100
        assertEquals(asymmetric.getDistance(imageColor2, imageColor1), measure.getDistance(imageColor2, paletteColor), 0);
    }
}
