package dev.nibblybits.lego.brick.grid;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

import dev.nibblybits.lego.brick.Brick;
import dev.nibblybits.lego.color.grid.MutableColorGridImpl;

import org.junit.Test;

public class BrickGridSplitterTest {

    private static final Color[] COLORS = { Color.RED, Color.WHITE, Color.BLACK };

    /* Runs of 1 to 12 units in random colors, or a single color when flat */
    private static BrickGrid createGrid(int width, int height, boolean flat) {
        Random random = new Random(1);
        MutableColorGridImpl colors = new MutableColorGridImpl(width, height);
        for (int y = 0; y < height; y++) {
            int x = 0;
            while (x < width) {
                Color color = COLORS[flat ? 0 : random.nextInt(COLORS.length)];
                for (int end = Math.min(width, x + 1 + random.nextInt(12)); x < end; x++) {
                    colors.setColor(color, x, y);
                }
            }
        }
        return new BrickGridTransform().apply(colors);
    }

    private static List<Integer> getWidths(BrickGrid grid, int row) {
        List<Integer> widths = new ArrayList<>();
        for (int x = 0; x < grid.getWidth(); x += grid.getBrick(x, row).getWidth()) {
            widths.add(grid.getBrick(x, row).getWidth());
        }
        return widths;
    }

    private static void assertValid(Function<BrickGrid, BrickGrid> splitter) {
        BrickGrid input = createGrid(75, 50, false);
        BrickGrid output = splitter.apply(input);
        for (int y = 0; y < output.getHeight(); y++) {
            int x = 0;
            while (x < output.getWidth()) {
                Brick brick = output.getBrick(x, y);
                assertTrue("Width " + brick.getWidth(), brick.getWidth() >= 1 && brick.getWidth() <= 4);
                int end = x + brick.getWidth();
                assertTrue("Brick exceeds the grid", end <= output.getWidth());
                for (; x < end; x++) {
                    assertEquals(brick, output.getBrick(x, y));
                    assertEquals(input.getColor(x, y), output.getColor(x, y));
                }
            }
        }
    }

    @Test
    public void splittersFillEveryRowWithBricksUpTo4Wide() {
        assertValid(new SimpleBrickGridSplitter());
        assertValid(new BrickGridSplitter1());
        assertValid(new BrickGridSplitter2());
    }

    @Test
    public void simpleSplitterUsesWidestBricks() {
        BrickGrid grid = new SimpleBrickGridSplitter().apply(createGrid(10, 2, true));
        assertEquals(Arrays.asList(4, 4, 2), getWidths(grid, 0));
        assertEquals(Arrays.asList(4, 4, 2), getWidths(grid, 1));
    }

    @Test
    public void splitter1PutsSeamsInTheMiddleOfBricksInThePreviousRow() {
        BrickGrid grid = new BrickGridSplitter1().apply(createGrid(16, 3, true));
        assertEquals(Arrays.asList(4, 4, 4, 4), getWidths(grid, 0));
        assertEquals(Arrays.asList(2, 4, 4, 4, 2), getWidths(grid, 1));
        assertEquals(Arrays.asList(4, 4, 4, 4), getWidths(grid, 2));
    }

    @Test
    public void splitter1DoesNotStackSeams() {
        BrickGrid grid = new BrickGridSplitter1().apply(createGrid(75, 20, true));
        for (int y = 1; y < grid.getHeight(); y++) {
            for (int x = 1; x < grid.getWidth(); x++) {
                if (grid.getBrick(x - 1, y) != grid.getBrick(x, y)) {
                    assertEquals("Row " + y + " column " + x, grid.getBrick(x - 1, y - 1), grid.getBrick(x, y - 1));
                }
            }
        }
    }
}
