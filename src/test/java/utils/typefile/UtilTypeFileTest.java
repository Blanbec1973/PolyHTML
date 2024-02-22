package utils.typefile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class UtilTypeFileTest {
    private static UtilTypeFile utilTypeFile = new UtilTypeFile();

    @Test
    void isPDF() {
        assertFalse(utilTypeFile.isPDF(new File("toto.txt")));
        assertTrue(utilTypeFile.isPDF(new File("toto.pdf")));
        assertTrue(utilTypeFile.isPDF(new File("toto.PDF")));
        assertTrue(utilTypeFile.isPDF(new File("c:/Users/Downloads/toto.pdf")));
        assertFalse(utilTypeFile.isPDF(new File("c:/Users/Downloads/pdf/toto.txt")));
    }

}