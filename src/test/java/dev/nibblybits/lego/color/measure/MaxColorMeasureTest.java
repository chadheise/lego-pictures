package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class MaxColorMeasureTest {

    private final ColorMeasure measure = new MaxColorMeasure();

    @Test
    public void comparesTheStrongestChannel() {
        assertEquals(55, measure.getDistance(new Color(200, 10, 20), Color.WHITE), 0);
        assertEquals(55, measure.getDistance(new Color(10, 200, 20), Color.WHITE), 0);
        assertEquals(55, measure.getDistance(new Color(10, 20, 200), Color.WHITE), 0);
    }

    /* Yellow has no blue, so comparing blue would make it identical to black */
    @Test
    public void neverComparesTheWeakestChannelWhenTwoAreTied() {
        assertEquals(255, measure.getDistance(Color.YELLOW, Color.BLACK), 0);
        assertEquals(255, measure.getDistance(Color.CYAN, Color.BLACK), 0);
        assertEquals(255, measure.getDistance(Color.MAGENTA, Color.BLACK), 0);
    }
}
