package dev.nibblybits.lego.color.measure;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import org.junit.Test;

public class ExplodingEuclideanColorMeasure2Test {

    private final ColorMeasure measure = new ExplodingEuclideanColorMeasure2(1, 1, 1, 15);

    /* With factors of 1, strong channels are boosted all the way to 255 */
    private void assertBoostedTo(Color expected, Color color) {
        assertEquals(0, measure.getDistance(color, expected), 0);
    }

    @Test
    public void boostsStrongChannels() {
        assertBoostedTo(new Color(255, 100, 100), new Color(200, 100, 100));
        assertBoostedTo(new Color(255, 255, 100), new Color(200, 190, 100));
        assertBoostedTo(new Color(100, 255, 255), new Color(100, 200, 190));
        assertBoostedTo(new Color(100, 100, 100), new Color(100, 100, 100));
    }

    @Test
    public void boostsBothChannelsWhenTheyDifferByExactlyTheThreshold() {
        assertBoostedTo(new Color(255, 255, 100), new Color(200, 185, 100));
        assertBoostedTo(new Color(100, 255, 255), new Color(100, 200, 185));
    }
}
