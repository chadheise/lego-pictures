package io.chadheise.lego.color.grid;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import io.chadheise.lego.color.merger.AverageColorMerger;
import io.chadheise.lego.color.merger.ModeColorMerger;

import org.junit.Test;

public class LegoRectangleColorGridTransformTest {

    private static ColorGrid createGrid(int width, int height, Color color) {
        MutableColorGridImpl grid = new MutableColorGridImpl(width, height);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid.setColor(color, x, y);
            }
        }
        return grid;
    }

    @Test
    public void countsEveryPixel() {
        // 12 pixels tall for 10 wide is a single brick
        MutableColorGrid grid = (MutableColorGrid) createGrid(10, 12, new Color(120, 120, 120));
        grid.setColor(Color.BLACK, 0, 0);
        assertEquals(new Color(119, 119, 119),
                new LegoRectangleColorGridTransform(1, new AverageColorMerger()).apply(grid).getColor(0, 0));
        assertEquals(new Color(120, 120, 120),
                new LegoRectangleColorGridTransform(1, new ModeColorMerger()).apply(grid).getColor(0, 0));
    }
}
