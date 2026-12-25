package dev.nibblybits.lego.color.merger;

import static org.junit.Assert.assertEquals;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

public class SquaredAverageColorMergerTest {

    private final ColorMerger merger = new SquaredAverageColorMerger();

    @Test
    public void averagesSquaredValues() {
        assertEquals(new Color(5, 50, 0), merger.apply(Arrays.asList(new Color(1, 10, 0), new Color(7, 70, 0))));
    }

    @Test
    public void mergesLargeAreas() {
        assertEquals(Color.WHITE, merger.apply(Collections.nCopies(200 * 200, Color.WHITE)));
    }
}
