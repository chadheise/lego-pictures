package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class Max2ColorMeasureTest {

    private final ColorMeasure measure = new Max2ColorMeasure();

    @Test
    public void ignoresTheWeakestChannel() {
        assertEquals(5, measure.getDistance(new Color(10, 103, 204), new Color(90, 100, 200)), 1e-9);
        assertEquals(5, measure.getDistance(new Color(103, 10, 204), new Color(100, 90, 200)), 1e-9);
        assertEquals(5, measure.getDistance(new Color(103, 204, 10), new Color(100, 200, 90)), 1e-9);
    }

    @Test
    public void tellsColorsApartWhenTheWeakestChannelsAreTied() {
        assertEquals(0, measure.getDistance(Color.RED, Color.RED), 0);
        assertEquals(255, measure.getDistance(Color.RED, Color.BLACK), 0);
        assertEquals(0, measure.getDistance(Color.GRAY, Color.GRAY), 0);
        assertEquals(128 * Math.sqrt(2), measure.getDistance(Color.GRAY, Color.BLACK), 1e-9);
    }
}
