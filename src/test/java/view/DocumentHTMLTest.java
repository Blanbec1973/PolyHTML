package view;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DocumentHTMLTest {
    @TempDir
    Path outputDirectory;

    @Test
    void writesHtmlHeadAndBodyToFile() throws IOException {
        DocumentHTML document = new DocumentHTML();
        document.buildHead("Polyphonies");
        document.buildBody("<h1>Accueil</h1>");
        Path output = outputDirectory.resolve("home.html");

        document.saveToFile(output.toFile());

        String html = Files.readString(output);
        assertTrue(html.startsWith("<html><!doctype html>"));
        assertTrue(html.contains("<html lang=\"fr\">"));
        assertTrue(html.contains("<title>Polyphonies</title>"));
        assertTrue(html.contains("<body>\n<h1>Accueil</h1>\n</body>"));
        assertTrue(html.endsWith("</html>"));
    }
}
