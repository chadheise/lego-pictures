package dev.nibblybits.lego.color.space;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

/* Expected values are the standard sRGB (D65) to L*a*b* conversions */
public class RGBToLabTest {

    private static void assertLab(Color color, double l, double a, double b) {
        ColorLab lab = new RGBToXYZ().andThen(new XYZToLab()).apply(color);
        assertEquals("L", l, lab.getL(), 0.05);
        assertEquals("a", a, lab.getA(), 0.05);
        assertEquals("b", b, lab.getB(), 0.05);
    }

    @Test
    public void convertsNeutrals() {
        assertLab(Color.WHITE, 100, 0, 0);
        assertLab(Color.BLACK, 0, 0, 0);
    }

    @Test
    public void convertsPrimaries() {
        assertLab(Color.RED, 53.24, 80.09, 67.20);
        assertLab(Color.GREEN, 87.73, -86.18, 83.18);
        assertLab(Color.BLUE, 32.30, 79.19, -107.86);
    }

    /* Very dark colors use the linear part of the curve */
    @Test
    public void convertsNearBlack() {
        assertLab(new Color(1, 1, 1), 0.27, 0, 0);
    }
}
