package dev.nibblybits.lego.app;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MainTest {

    @Test
    public void writesMetadataNextToTheImage() {
        assertEquals("out/image.txt", Main.getMetadataPath("out/image.png"));
        assertEquals("image.v2.txt", Main.getMetadataPath("image.v2.png"));
        assertEquals("image.txt", Main.getMetadataPath("image"));
        assertEquals("../out/image.txt", Main.getMetadataPath("../out/image"));
        assertEquals("C:\\my.files\\image.txt", Main.getMetadataPath("C:\\my.files\\image"));
    }
}
