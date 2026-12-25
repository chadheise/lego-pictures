package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class SquaredEuclideanColorMeasureTest {

    private final ColorMeasure measure = new SquaredEuclideanColorMeasure();

    @Test
    public void measuresSquaredValues() {
        // 20^2 - 10^2 = 300 and 25^2 - 15^2 = 400
        assertEquals(500, measure.getDistance(new Color(20, 25, 0), new Color(10, 15, 0)), 0.001);
        assertEquals(65025 * Math.sqrt(3), measure.getDistance(Color.WHITE, Color.BLACK), 0.001);
    }

    @Test
    public void isTheSameInBothDirections() {
        assertEquals(measure.getDistance(Color.WHITE, Color.BLACK), measure.getDistance(Color.BLACK, Color.WHITE), 0);
    }

    /* These differences used to cancel out */
    @Test
    public void tellsDifferentColorsApart() {
        assertEquals(65025 * Math.sqrt(2), measure.getDistance(Color.RED, Color.BLUE), 0.001);
    }
}
