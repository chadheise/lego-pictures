package dev.nibblybits.lego.brick.grid;

import java.util.function.Function;

import dev.nibblybits.lego.brick.Brick;

/* Splits a brick grid up into smaller individual bricks that have staggered seams */
public class BrickGridSplitter1 implements Function<BrickGrid, BrickGrid> {

    private static final int MAX_WIDTH = 4;

    // Best place to put a seam is 2 away from a seam above or below (for bricks
    // of length 4 or less)
    private static final int SEAM_OFFSET = 2;

    @Override
    public BrickGrid apply(BrickGrid brickGrid) {
        BrickGrid newGrid = new BrickGrid(brickGrid);
        for (int y = 0; y < newGrid.getHeight(); y++) {
            int x = 0;
            while (x < newGrid.getWidth()) {
                Brick brick = newGrid.getBrick(x, y);
                int end = x + brick.getWidth();
                while (x < end) {
                    int width = chooseWidth(newGrid, x, y, end - x);
                    newGrid.setBrick(new Brick(brick.getColor(), width), x, y);
                    x += width;
                }
            }
        }
        return newGrid;
    }

    /**
     * Chooses the width of the next brick in a run of a single color
     *
     * @param remainingWidth
     *            the width of the run that is still to be filled
     */
    private int chooseWidth(BrickGrid brickGrid, int column, int row, int remainingWidth) {
        int maxWidth = Math.min(MAX_WIDTH, remainingWidth);
        // For the first row, make the largest bricks possible
        if (row == 0) {
            return maxWidth;
        }
        // Prefer a seam that is 2 away from a seam in the previous row
        for (int width = maxWidth; width > 0; width--) {
            if (isSeamAllowed(brickGrid, column, row, width, remainingWidth)
                    && isSeamInPreviousRow(brickGrid, column + width - SEAM_OFFSET, row)) {
                return width;
            }
        }
        // Otherwise use the largest brick that doesn't line up with a seam in the previous row
        for (int width = maxWidth; width > 0; width--) {
            if (isSeamAllowed(brickGrid, column, row, width, remainingWidth)) {
                return width;
            }
        }
        // If a seam cannot be avoided, use the largest brick possible
        return maxWidth;
    }

    private boolean isSeamAllowed(BrickGrid brickGrid, int column, int row, int width, int remainingWidth) {
        // There is always a seam at the end of the run, where the color changes
        return width == remainingWidth || !isSeamInPreviousRow(brickGrid, column + width, row);
    }

    /* Returns true if there is a seam on the left of the column in the previous row */
    private boolean isSeamInPreviousRow(BrickGrid brickGrid, int column, int row) {
        if (column < 0) {
            return false;
        } else if (column == 0) { // The left side of the image is treated as a seam
            return true;
        }
        int previousRow = row - 1;
        return brickGrid.getBrick(column - 1, previousRow) != brickGrid.getBrick(column, previousRow);
    }

}
