package io.chadheise.lego.color.transform;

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
    public void weightsChannelsByBrightness() {
        assertEquals(new Color(54, 54, 54), transform.apply(Color.RED));
        assertEquals(new Color(182, 182, 182), transform.apply(Color.GREEN));
        assertEquals(new Color(18, 18, 18), transform.apply(Color.BLUE));
    }
}
