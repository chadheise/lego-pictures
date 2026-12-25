package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class RedMeanColorMeasureTest {

    private final ColorMeasure measure = new RedMeanColorMeasure();

    @Test
    public void weightsByTheMeanRedOfBothColors() {
        // Mean red is 128, so the weights are 2 + 128/256, 4 and 2 + 127/256
        double expected = Math.sqrt(2.5 * 56 * 56 + 4 * 10 * 10 + (2 + 127 / 256.0) * 20 * 20);
        assertEquals(expected, measure.getDistance(new Color(100, 50, 60), new Color(156, 60, 40)), 1e-9);
    }

    @Test
    public void isTheSameInBothDirections() {
        assertEquals(measure.getDistance(Color.RED, Color.BLUE), measure.getDistance(Color.BLUE, Color.RED), 1e-9);
    }
}
