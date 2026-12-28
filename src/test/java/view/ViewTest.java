package view;

import catalog.Catalog;
import catalog.Domain;
import control.Control;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ViewTest {
    @TempDir
    Path siteRoot;

    @Test
    void buildsHomeDomainAndCoursePagesFromCatalog() throws IOException {
        Files.createFile(siteRoot.resolve("Cours 2.1 - 0 - Seed.pdf"));
        Control.main(new String[]{siteRoot.toString()});
        Catalog catalog = new Catalog();
        catalog.add(Path.of("melody.pdf"), 5, Domain.MELODIE, "Test melody", 0, 0);

        new View(catalog).buildSite();

        assertTrue(readPage("home.html").contains("Polyphonies"));
        assertTrue(readPage("MELODIE.html").contains("5 - Test melody"));
        assertTrue(readPage("MELODIE5.html").contains("MELODIE - 5 - Test melody"));
    }

    private String readPage(String name) throws IOException {
        return Files.readString(siteRoot.resolve("html").resolve(name));
    }
}
