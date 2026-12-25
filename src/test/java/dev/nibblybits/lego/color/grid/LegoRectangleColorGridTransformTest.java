package dev.nibblybits.lego.color.grid;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import dev.nibblybits.lego.color.merger.AverageColorMerger;
import dev.nibblybits.lego.color.merger.ModeColorMerger;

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

    @Test
    public void usesTheWholeImage() {
        // 19 pixels don't divide evenly over 10 bricks. The last column is the only red one
        MutableColorGrid grid = (MutableColorGrid) createGrid(19, 19, Color.BLACK);
        for (int y = 0; y < 19; y++) {
            grid.setColor(Color.RED, 18, y);
        }
        ColorGrid output = new LegoRectangleColorGridTransform(10, new AverageColorMerger()).apply(grid);
        assertEquals(new Color(127, 0, 0), output.getColor(9, 0));
        assertEquals(Color.BLACK, output.getColor(8, 0));
    }

    @Test
    public void repeatsPixelsWhenTheImageIsSmallerThanTheGrid() {
        MutableColorGrid grid = (MutableColorGrid) createGrid(2, 2, Color.RED);
        grid.setColor(Color.BLUE, 1, 0);
        grid.setColor(Color.BLUE, 1, 1);
        ColorGrid output = new LegoRectangleColorGridTransform(12, new AverageColorMerger()).apply(grid);
        assertEquals(10, output.getHeight());
        assertEquals(Color.RED, output.getColor(5, 9));
        assertEquals(Color.BLUE, output.getColor(6, 9));
    }

    @Test
    public void isAtLeastOneBrickTall() {
        ColorGrid output = new LegoRectangleColorGridTransform(10, new AverageColorMerger())
                .apply(createGrid(100, 2, Color.RED));
        assertEquals(1, output.getHeight());
        assertEquals(Color.RED, output.getColor(9, 0));
    }
}
