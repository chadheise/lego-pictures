package dev.nibblybits.lego.app;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.function.Function;

import javax.imageio.ImageIO;

import com.beust.jcommander.JCommander;
import com.google.inject.Guice;
import com.google.inject.Injector;

import dev.nibblybits.lego.brick.grid.*;
import dev.nibblybits.lego.color.grid.*;
import dev.nibblybits.lego.color.measure.*;
import dev.nibblybits.lego.color.merger.*;
import dev.nibblybits.lego.color.palette.ColorPalette;
import dev.nibblybits.lego.color.transform.ColorPaletteColorTransform;
import dev.nibblybits.lego.guice.LegoModule;

public class Main {

    public static void main(final String[] argv) throws IOException {
        // Use PNG not JPEG to avoid compression artifacts
        String imageFormat = "PNG";

        Args args = new Args();
        JCommander.newBuilder()
                .addObject(args)
                .args(argv)
                .build();

        Injector injector = Guice.createInjector(new LegoModule(args.getColorsFile()));

        // Initialize color manipulation objects
        ColorPalette palette = injector.getInstance(ColorPalette.class);
        ColorMeasure colorMeasure = new RedMeanColorMeasure();
        Function<Color, Color> colorTransform = new ColorPaletteColorTransform(palette, colorMeasure);
        Function<ColorGrid, ColorGrid> colorGridTransform = new ColorColorGridTransform(colorTransform);

        // Read input image & convert to ColorGrid interface
        BufferedImage inputImage = ImageIO.read(new File(args.getInputFile()));
        ColorGrid colorGrid = new BufferedImageColorGridTransform().apply(inputImage);

        // Transform the input image to the color palettes colors
        if (args.getPreColorTransform()) {
            colorGrid = colorGridTransform.apply(colorGrid);
        }

        // Output after converting the color palette but before merging into lego bricks
//        ColorGridPrinter.print(colorGrid, 1, 1, args.getOutputFile(), imageFormat);
//        System.exit(0);

        // Transform color grid based on rectangular lego brick shapes
        ColorMerger colorMerger = new SquaredAverageColorMerger();
        colorGrid = new LegoRectangleColorGridTransform(args.getWidth(), colorMerger)
                .apply(colorGrid);

        // Manipulate colors
        colorGrid = colorGridTransform.apply(colorGrid);

        // Convert to bricks by joining adjacent matching colors and subdividing into bricks
        Function<BrickGrid, BrickGrid> brickSplitter = new BrickGridSplitter2();
        BrickGrid brickGrid = new BrickGridTransform()
                .andThen(brickSplitter)
                .apply(colorGrid);

        // Generate output image
        BufferedImage outputImage = new BufferedImageBrickGridTransform().apply(brickGrid);
        ImageIO.write(outputImage, imageFormat, new File(args.getOutputFile()));

        // Generate metadata output
        String outputTextFilePath = getMetadataPath(args.getOutputFile());

        MetadataWriter metadataWriter = new MetadataWriter(
                args,
                args.getPreColorTransform(),
                palette,
                colorMeasure,
                colorMerger,
                brickSplitter,
                brickGrid);
        metadataWriter.writeFile(outputTextFilePath);
//        metadataWriter.writeSystemOut();
        System.out.println("Output image: " + args.getOutputFile());
        System.out.println("Output metadata: " + outputTextFilePath);
    }

    /* Replaces the extension of the output file, if it has one, with .txt */
    static String getMetadataPath(final String outputFile) {
        return outputFile.replaceFirst("(?<=[^/\\\\])\\.[^./\\\\]*$", "") + ".txt";
    }

}
