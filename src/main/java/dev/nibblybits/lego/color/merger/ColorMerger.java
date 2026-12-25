package dev.nibblybits.lego.color.merger;

import dev.nibblybits.lego.color.grid.ColorGrid;

import java.awt.Color;
import java.util.Collection;
import java.util.function.Function;

/* Interface for combining multiple colors into a single color */
public interface ColorMerger extends Function<Collection<Color>, Color> {

}
