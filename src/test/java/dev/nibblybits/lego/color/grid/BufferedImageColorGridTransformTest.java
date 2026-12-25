package dev.nibblybits.lego.color.grid;

import static org.junit.Assert.assertEquals;

import java.awt.Color;
import java.awt.image.BufferedImage;

import org.junit.Test;

public class BufferedImageColorGridTransformTest {

    @Test
    public void showsTransparentPixelsOnWhite() {
        BufferedImage image = new BufferedImage(3, 1, BufferedImage.TYPE_INT_ARGB);
        image.setRGB(0, 0, 0x00000000);
        image.setRGB(1, 0, 0xFF102030);
        image.setRGB(2, 0, 0x80FF0000);
        ColorGrid grid = new BufferedImageColorGridTransform().apply(image);
        assertEquals(Color.WHITE, grid.getColor(0, 0));
        assertEquals(new Color(0x102030), grid.getColor(1, 0));
        assertEquals(new Color(255, 127, 127), grid.getColor(2, 0));
    }
}
