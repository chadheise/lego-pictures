package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class WeightedEuclideanColorMeasureTest {

    private final ColorMeasure measure = new WeightedEuclideanColorMeasure();

    @Test
    public void weightsBlueMoreInDarkReds() {
        assertEquals(Math.sqrt(2 * 100 + 4 * 400 + 3 * 900),
                measure.getDistance(new Color(10, 20, 30), new Color(0, 0, 0)), 1e-9);
    }

    @Test
    public void weightsRedMoreInBrightReds() {
        assertEquals(Math.sqrt(3 * 100 + 4 * 400 + 2 * 900),
                measure.getDistance(new Color(245, 20, 30), new Color(255, 0, 0)), 1e-9);
    }

    @Test
    public void isTheSameInBothDirections() {
        Color color1 = new Color(200, 30, 90);
        Color color2 = new Color(20, 140, 70);
        assertEquals(measure.getDistance(color1, color2), measure.getDistance(color2, color1), 1e-9);
    }
}
