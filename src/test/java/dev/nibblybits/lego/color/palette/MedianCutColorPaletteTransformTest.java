package dev.nibblybits.lego.color.palette;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class MedianCutColorPaletteTransformTest {

    private static Set<Color> cut(int numSplits, Color... colors) {
        ColorPalette palette = new FixedColorPalette(new HashSet<>(Arrays.asList(colors)));
        return new MedianCutColorPaletteTransform(numSplits).apply(palette).getColors();
    }

    @Test
    public void splitsTheChannelWithTheWidestRange() {
        Set<Color> colors = cut(1,
                new Color(0, 0, 0), new Color(10, 2, 10), new Color(1, 1, 200), new Color(11, 3, 210));
        assertTrue(colors.toString(),
                colors.containsAll(Arrays.asList(new Color(5, 1, 5), new Color(6, 2, 205))));
    }

    @Test
    public void ignoresTheNarrowestChannelWhenTheOthersAreTied() {
        Set<Color> colors = cut(1,
                new Color(0, 0, 0), new Color(10, 10, 3), new Color(200, 200, 1), new Color(210, 210, 2));
        assertTrue(colors.toString(),
                colors.containsAll(Arrays.asList(new Color(5, 5, 1), new Color(205, 205, 1))));
    }

    @Test
    public void producesTwoToThePowerOfNumSplitsColors() {
        Color[] colors = new Color[64];
        for (int i = 0; i < colors.length; i++) {
            colors[i] = new Color(i * 4, i, 0);
        }
        assertEquals(1, cut(0, colors).size());
        assertEquals(2, cut(1, colors).size());
        assertEquals(8, cut(3, colors).size());
    }

    @Test
    public void keepsEveryColorWhenThereAreFewerThanRequested() {
        assertEquals(new HashSet<>(Arrays.asList(Color.RED, Color.GREEN, Color.BLUE)),
                cut(4, Color.RED, Color.GREEN, Color.BLUE));
        assertEquals(new HashSet<>(), cut(2));
    }
}
