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
import java.util.stream.IntStream;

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
        assertTrue(html.contains("href=\"" + Control.getRootSite() + "CONTREPOINT.html\">"));
        assertTrue(html.contains("Contrepoint"));
        assertTrue(html.contains("href=\"" + Control.getRootSite() + "ARRANGEMENT.html\">"));
        assertTrue(html.contains("Arrangement"));
    }

    @Test
    void domainBuilderListsFileZeroAndFallsBackToFileTwo() throws IOException {
        Catalog catalog = new Catalog();
        catalog.add(element("melody-primary.pdf", 4, Domain.MELODIE, 0, "Primary"));
        catalog.add(element("melody-fallback.pdf", 4, Domain.MELODIE, 2, "Fallback"));
        catalog.add(element("harmony-fallback.pdf", 8, Domain.HARMONIE, 2, "Harmony"));
        catalog.add(element("contrepoint-course-41.pdf", 41, Domain.CONTREPOINT, 5, "Not a title"));
        catalog.add(element("contrepoint-course-55.pdf", 55, Domain.CONTREPOINT, 5, "Not a title"));
        catalog.add(element("arrangement-opening.pdf", 1, Domain.ARRANGEMENT, 0,
                "Arrangement"));

        new DomainPageBuilder(Domain.MELODIE).buildPage(catalog);
        new DomainPageBuilder(Domain.HARMONIE).buildPage(catalog);
        new DomainPageBuilder(Domain.CONTREPOINT).buildPage(catalog);
        new DomainPageBuilder(Domain.ARRANGEMENT).buildPage(catalog);

        String melody = readPage("MELODIE.html");
        assertTrue(melody.contains("4 - Primary"));
        assertFalse(melody.contains("4 - Fallback"));
        String harmony = readPage("HARMONIE.html");
        assertTrue(harmony.contains("8 - Harmony"));
        String contrepoint = readPage("CONTREPOINT.html");
        assertTrue(contrepoint.contains("41 - Titre à déterminer"));
        assertTrue(contrepoint.contains("CONTREPOINT41.html"));
        assertTrue(contrepoint.contains("55 - Titre à déterminer"));
        assertFalse(contrepoint.contains("55 - Not a title"));
        assertTrue(contrepoint.contains("CONTREPOINT55.html"));
        String arrangement = readPage("ARRANGEMENT.html");
        assertTrue(arrangement.contains("1 - Arrangement"));
        assertTrue(arrangement.contains("href=\"" + Control.getRootSite()
                + "ARRANGEMENT1.html\">"));
    }

    @Test
    void contrepointTitleConstantsCoverCoursesFortyOneThroughFiftyFive() {
        assertTrue(IntStream.rangeClosed(41, 55)
                .allMatch(course -> ContrepointConstants.COURSE_TITLES.get(course)
                        .equals(ContrepointConstants.TITLE_TO_BE_DETERMINED)));
        assertTrue(ContrepointConstants.COURSE_TITLES.containsKey(41));
        assertTrue(ContrepointConstants.COURSE_TITLES.containsKey(55));
        assertFalse(ContrepointConstants.COURSE_TITLES.containsKey(40));
        assertFalse(ContrepointConstants.COURSE_TITLES.containsKey(56));
    }

    @Test
    void courseBuilderEmbedsTheConfiguredFiles() throws IOException {
        Catalog catalog = new Catalog();
        catalog.add(element("contrepoint-opening.pdf", 41, Domain.CONTREPOINT, 0, "Contrepoint"));
        catalog.add(element("contrepoint-exercise.pdf", 41, Domain.CONTREPOINT, 5, "Exercise"));

        new CoursePageBuilder().buildPage(catalog);

        String html = readPage("CONTREPOINT41.html");
        assertTrue(html.contains("CONTREPOINT - 41 - Contrepoint"));
        assertTrue(html.contains("contrepoint-opening.pdf"));
        assertTrue(html.contains("contrepoint-exercise.pdf"));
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
