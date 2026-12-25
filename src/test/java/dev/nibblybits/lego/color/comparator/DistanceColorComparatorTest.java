package dev.nibblybits.lego.color.comparator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Color;

import dev.nibblybits.lego.color.measure.ColorMeasure;

import org.junit.Test;

public class DistanceColorComparatorTest {

    @Test
    public void ordersDistancesThatDifferByLessThanOne() {
        ColorMeasure measure = (color1, color2) -> color2.getRed() / 1000.0;
        DistanceColorComparator comparator = new DistanceColorComparator(Color.BLACK, measure);
        Color near = new Color(1, 0, 0);
        Color far = new Color(2, 0, 0);
        assertTrue(comparator.compare(near, far) < 0);
        assertTrue(comparator.compare(far, near) > 0);
        assertEquals(0, comparator.compare(near, near));
    }
}
