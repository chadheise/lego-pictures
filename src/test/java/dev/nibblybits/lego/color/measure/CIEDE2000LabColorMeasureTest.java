package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class CIEDE2000LabColorMeasureTest {

    private final ColorMeasure measure = new CIEDE2000LabColorMeasure();

    @Test
    public void matchesKnownDistances() {
        assertEquals(0, measure.getDistance(Color.RED, Color.RED), 0);
        assertEquals(100, measure.getDistance(Color.BLACK, Color.WHITE), 0.01);
        assertEquals(52.88, measure.getDistance(Color.RED, Color.BLUE), 0.05);
    }

    /* Moderate chroma in the blue region, where the formula's rotation term matters */
    @Test
    public void rotatesHueForMutedBlues() {
        assertEquals(4.1336, measure.getDistance(new Color(70, 90, 140), new Color(80, 85, 150)), 0.001);
    }
}
