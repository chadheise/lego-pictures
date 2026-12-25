package dev.nibblybits.lego.guice;

import com.google.inject.AbstractModule;

import dev.nibblybits.lego.color.palette.ColorPalette;
import dev.nibblybits.lego.guice.providers.ColorPaletteProvider;

public class LegoModule extends AbstractModule {

    private final String colorPaletteFilePath;

    public LegoModule(String colorPaletteFilePath) {
        this.colorPaletteFilePath = colorPaletteFilePath;
    }

    @Override
    protected void configure() {

        bind(ColorPalette.class).toProvider(new ColorPaletteProvider(this.colorPaletteFilePath));

    }

}
