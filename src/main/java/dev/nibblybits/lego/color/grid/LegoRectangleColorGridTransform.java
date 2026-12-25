package dev.nibblybits.lego.color.grid;

import java.awt.Color;
import java.util.Collection;
import java.util.ArrayList;
import java.util.function.Function;

import dev.nibblybits.lego.brick.BrickUnit;
import dev.nibblybits.lego.color.merger.ColorMerger;

/**
 * Takes as input a color grid and compresses the width and height to match a
 * desired width using rectangle Lego shaped pixels.
 */
public class LegoRectangleColorGridTransform implements Function<ColorGrid, ColorGrid> {

    private final int desiredWidth;
    private final ColorMerger colorMerger;

    public LegoRectangleColorGridTransform(int desiredWidth, ColorMerger colorMerger) {
        this.desiredWidth = desiredWidth;
        this.colorMerger = colorMerger;
    }

    @Override
    public ColorGrid apply(ColorGrid colorGrid) {
        int gridWidth = desiredWidth;
        int gridHeight = getGridHeight(colorGrid);
        MutableColorGrid outputColorGrid = new MutableColorGridImpl(gridWidth,
                gridHeight);

        for (int x = 0; x < gridWidth; x++) {
            for (int y = 0; y < gridHeight; y++) {
                Color gridColor = this.colorMerger.apply(getGridColors(colorGrid, x, y));
                outputColorGrid.setColor(gridColor, x, y);
            }
        }
        return outputColorGrid;
    }

    private int getGridHeight(ColorGrid colorGrid) {
        double heightWidthRatio = (double) colorGrid.getHeight()
                / (double) colorGrid.getWidth();
        double brickWidthToHeightRatio = BrickUnit.MILLIMETER_WIDTH
                / BrickUnit.MILLIMETER_HEIGHT;
        int height = (int) Math.round(heightWidthRatio * brickWidthToHeightRatio
                * (double) desiredWidth);
        return Math.max(1, height);

    }

    private Collection<Color> getGridColors(ColorGrid colorGrid, int x, int y) {
        int gridHeight = getGridHeight(colorGrid);
        int right = getEndPixel(x, desiredWidth, colorGrid.getWidth());
        int bottom = getEndPixel(y, gridHeight, colorGrid.getHeight());

        Collection<Color> gridPixelColors = new ArrayList<Color>();
        // Iterate pixels in grid
        for (int w = getStartPixel(x, desiredWidth, colorGrid.getWidth()); w < right; w++) {
            for (int h = getStartPixel(y, gridHeight, colorGrid.getHeight()); h < bottom; h++) {
                gridPixelColors.add(colorGrid.getColor(w, h));
            }
        }

        return gridPixelColors;
    }

    /* Spreads all the pixels over the grid as evenly as possible */
    private static int getStartPixel(int position, int gridSize, int numPixels) {
        return (int) ((long) position * numPixels / gridSize);
    }

    /* Always at least 1 pixel after the start, so that images smaller than the grid repeat pixels */
    private static int getEndPixel(int position, int gridSize, int numPixels) {
        return Math.max(getStartPixel(position, gridSize, numPixels) + 1,
                getStartPixel(position + 1, gridSize, numPixels));
    }

}
