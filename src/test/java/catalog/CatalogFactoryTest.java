package catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CatalogFactoryTest {
    @TempDir
    Path inputDirectory;

    @Test
    void loadsArrangementContrepointAndExistingCourseFileNames() throws IOException {
        createFile("Cours A1 - 0 - Arrangement title.pdf");
        createFile("Cours A12 - 14 - Arrangement section.pdf");
        createFile("Cours C41 - 0 - Contrepoint title.pdf");
        createFile("Cours C55 - 5 - Contrepoint section.pdf");
        createFile("Cours 12.1 - 5 - Melody section.pdf");

        Catalog catalog = new Catalog();
        new CatalogFactory(catalog, inputDirectory.toFile().listFiles());

        assertEquals(5, catalog.getSize());
        CatalogElement arrangement = find(catalog, Domain.ARRANGEMENT, 1, 0);
        assertEquals("Arrangement title", arrangement.getSubject());
        assertEquals(0, arrangement.getTpNumber());

        CatalogElement arrangementTwelve = find(catalog, Domain.ARRANGEMENT, 12, 14);
        assertEquals("Arrangement section", arrangementTwelve.getSubject());
        assertEquals(1, arrangementTwelve.getTpNumber());

        CatalogElement contrepoint = find(catalog, Domain.CONTREPOINT, 41, 0);
        assertEquals("Contrepoint title", contrepoint.getSubject());
        assertEquals(0, contrepoint.getTpNumber());

        CatalogElement contrepointFiftyFive = find(catalog, Domain.CONTREPOINT, 55, 5);
        assertEquals("Contrepoint section", contrepointFiftyFive.getSubject());
        assertEquals(0, contrepointFiftyFive.getTpNumber());

        CatalogElement melody = find(catalog, Domain.MELODIE, 12, 5);
        assertEquals("Melody section", melody.getSubject());
        assertEquals(Path.of("Cours 12.1 - 5 - Melody section.pdf"), melody.getPath());
        assertEquals(0, melody.getTpNumber());
    }

    @Test
    void ignoresUnrecognizedFilesAndDoesNotRecurseIntoDirectories() throws IOException {
        createFile("notes.txt");
        Path subdirectory = Files.createDirectory(inputDirectory.resolve("subdirectory"));
        Files.createFile(subdirectory.resolve("Cours A2 - 0 - Nested.pdf"));

        Catalog catalog = new Catalog();
        new CatalogFactory(catalog, inputDirectory.toFile().listFiles());

        assertEquals(0, catalog.getSize());
    }

    @Test
    void rejectsSpecialDomainNumbersLongerThanTwoDigits() throws IOException {
        createFile("Cours A123 - 0 - Invalid.pdf");

        Catalog catalog = new Catalog();
        File[] arrangementFiles = inputDirectory.toFile().listFiles();
        assertThrows(IllegalArgumentException.class,
                () -> new CatalogFactory(catalog, arrangementFiles));

        Files.delete(inputDirectory.resolve("Cours A123 - 0 - Invalid.pdf"));
        createFile("Cours C123 - 0 - Invalid.pdf");
        File[] contrepointFiles = inputDirectory.toFile().listFiles();
        assertThrows(IllegalArgumentException.class,
                () -> new CatalogFactory(new Catalog(), contrepointFiles));
    }

    private void createFile(String name) throws IOException {
        Files.createFile(inputDirectory.resolve(name));
    }

    private CatalogElement find(Catalog catalog, Domain domain, int course, int fileNumber) {
        return catalog.getCatalogElements().stream()
                .filter(element -> element.getDomain() == domain
                        && element.getCourseNumber() == course
                        && element.getFileNumber() == fileNumber)
                .findFirst()
                .orElseThrow();
    }
}
