package pagebuilder;

import catalog.Catalog;
import catalog.CatalogElement;
import catalog.Domain;
import control.Control;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PageBuildersTest {
    @TempDir
    Path siteRoot;

    @BeforeEach
    void initializeSitePaths() throws IOException {
        Files.createFile(siteRoot.resolve("Cours 2.1 - 0 - Seed.pdf"));
        Control.main(new String[]{siteRoot.toString()});
    }

    @Test
    void homeBuilderWritesTheHomePage() throws IOException {
        new HomePageBuilder().buildPage("Polyphonies");

        String html = readPage("home.html");
        assertTrue(html.contains("<title>Polyphonies</title>"));
        assertTrue(html.contains("Mélodie"));
        assertTrue(html.contains("Harmonie"));
    }

    @Test
    void domainBuilderListsFileZeroAndFallsBackToFileTwo() throws IOException {
        Catalog catalog = new Catalog();
        catalog.add(element("melody-primary.pdf", 4, Domain.MELODIE, 0, "Primary"));
        catalog.add(element("melody-fallback.pdf", 4, Domain.MELODIE, 2, "Fallback"));
        catalog.add(element("harmony-fallback.pdf", 8, Domain.HARMONIE, 2, "Harmony"));

        new DomainPageBuilder(Domain.MELODIE).buildPage(catalog);
        new DomainPageBuilder(Domain.HARMONIE).buildPage(catalog);

        String melody = readPage("MELODIE.html");
        assertTrue(melody.contains("4 - Primary"));
        assertFalse(melody.contains("4 - Fallback"));
        assertTrue(readPage("HARMONIE.html").contains("8 - Harmony"));
    }

    @Test
    void courseBuilderEmbedsTheConfiguredFiles() throws IOException {
        Catalog catalog = new Catalog();
        catalog.add(element("arrangement-opening.pdf", 3, Domain.ARRANGEMENT, 0, "Arrangement"));
        catalog.add(element("arrangement-exercise.pdf", 3, Domain.ARRANGEMENT, 5, "Exercise"));

        new CoursePageBuilder().buildPage(catalog);

        String html = readPage("ARRANGEMENT3.html");
        assertTrue(html.contains("ARRANGEMENT - 3 - Arrangement"));
        assertTrue(html.contains("arrangement-opening.pdf"));
        assertTrue(html.contains("arrangement-exercise.pdf"));
        assertTrue(html.contains("width=\"1200\" height=\"600\""));
    }

    private CatalogElement element(String path, int course, Domain domain, int fileNumber,
                                   String subject) {
        return new CatalogElement(Path.of(path), course, domain, subject, fileNumber, 0);
    }

    private String readPage(String name) throws IOException {
        return Files.readString(siteRoot.resolve("html").resolve(name));
    }
}
