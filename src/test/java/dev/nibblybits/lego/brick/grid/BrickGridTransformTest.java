package dev.nibblybits.lego.brick.grid;

import static org.junit.Assert.assertEquals;

import java.awt.Color;

import dev.nibblybits.lego.brick.Brick;
import dev.nibblybits.lego.color.grid.MutableColorGridImpl;

import org.junit.Test;

public class BrickGridTransformTest {

    /* A separate Color object for every pixel, as when reading from an image */
    private static BrickGrid createGrid(int width) {
        MutableColorGridImpl colors = new MutableColorGridImpl(width, 1);
        for (int x = 0; x < width; x++) {
            colors.setColor(new Color(1, 2, 3), x, 0);
        }
        return new BrickGridTransform().apply(colors);
    }

    @Test
    public void joinsEqualColors() {
        assertEquals(6, createGrid(6).getBrick(0, 0).getWidth());
    }

    @Test
    public void mergerJoinsEqualColors() {
        BrickGrid grid = new BrickGrid(2, 1);
        grid.setBrick(new Brick(new Color(1, 2, 3), 1), 0, 0);
        grid.setBrick(new Brick(new Color(1, 2, 3), 1), 1, 0);
        assertEquals(2, new BrickGridMerger(2).apply(grid).getBrick(0, 0).getWidth());
    }
}
