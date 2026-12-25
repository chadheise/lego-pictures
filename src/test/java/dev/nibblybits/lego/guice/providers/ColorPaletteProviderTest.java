package dev.nibblybits.lego.guice.providers;

import static org.junit.Assert.assertEquals;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class ColorPaletteProviderTest {

    private static Set<Color> read(String csv) throws IOException {
        Path file = Files.createTempFile("palette", ".csv");
        try {
            Files.writeString(file, csv);
            return new HashSet<>(new ColorPaletteProvider(file.toString()).get().getColors());
        } finally {
            Files.delete(file);
        }
    }

    private static final Set<Color> EXPECTED = new HashSet<>(Arrays.asList(new Color(1, 2, 3), Color.RED));

    @Test
    public void readsHexAndRgbColumns() throws IOException {
        assertEquals(EXPECTED, read("Name,HexColor\nInk,#010203\nRed,#FF0000"));
        assertEquals(EXPECTED, read("r,g,b\r\n1,2,3\r\n255,0,0\r\n"));
    }

    @Test
    public void ignoresBlankLines() throws IOException {
        assertEquals(EXPECTED, read("r,g,b\n1,2,3\n\n255,0,0\n\n"));
    }

    @Test
    public void ignoresSpacesAroundValues() throws IOException {
        assertEquals(EXPECTED, read("r, g, b\n1, 2, 3\n255, 0, 0"));
        assertEquals(EXPECTED, read("Name, HexColor\nInk, #010203\nRed, #FF0000 "));
    }

    @Test
    public void ignoresAByteOrderMark() throws IOException {
        assertEquals(EXPECTED, read("\uFEFFr,g,b\n1,2,3\n255,0,0"));
    }
}
