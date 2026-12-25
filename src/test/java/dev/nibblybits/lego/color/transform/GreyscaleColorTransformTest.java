package dev.nibblybits.lego.color.transform;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class GreyscaleColorTransformTest {

    private final GreyscaleColorTransform transform = new GreyscaleColorTransform();

    @Test
    public void leavesGreysUnchanged() {
        for (int value = 0; value <= 255; value++) {
            Color grey = new Color(value, value, value);
            assertEquals(grey, transform.apply(grey));
        }
    }

    @Test
    public void keepsTheBrightnessOfColors() {
        assertEquals(new Color(127, 127, 127), transform.apply(Color.RED));
        assertEquals(new Color(220, 220, 220), transform.apply(Color.GREEN));
        assertEquals(new Color(76, 76, 76), transform.apply(Color.BLUE));
    }
}
