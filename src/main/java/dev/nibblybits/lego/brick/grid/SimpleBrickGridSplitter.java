package dev.nibblybits.lego.brick.grid;

import java.util.function.Function;

import dev.nibblybits.lego.brick.Brick;

/* Splits a brick grid up into bricks up to 4 wide, using the widest bricks possible and ignoring
   where the seams are in other rows */
public class SimpleBrickGridSplitter implements Function<BrickGrid, BrickGrid> {

    private static final int MAX_WIDTH = 4;

    @Override
    public BrickGrid apply(BrickGrid brickGrid) {
        BrickGrid newGrid = new BrickGrid(brickGrid);
        for (int y = 0; y < newGrid.getHeight(); y++) {
            int x = 0;
            while (x < newGrid.getWidth()) {
                Brick brick = newGrid.getBrick(x, y);
                int end = x + brick.getWidth();
                while (x < end) {
                    int width = Math.min(MAX_WIDTH, end - x);
                    newGrid.setBrick(new Brick(brick.getColor(), width), x, y);
                    x += width;
                }
            }
        }
        return newGrid;
    }

}
