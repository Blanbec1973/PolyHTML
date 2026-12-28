package control;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SiteGenerationIntegrationTest {
    @TempDir
    Path inputDirectory;

    @Test
    void buildsHomeDomainAndCoursePagesIncludingArrangementAndContrepoint() throws IOException {
        Path outputDirectory = Files.createDirectory(inputDirectory.resolve("html"));
        Files.writeString(outputDirectory.resolve("stale.html"), "stale output");
        Files.createFile(inputDirectory.resolve("Cours 12.1 - 0 - Melody.pdf"));
        Files.createFile(inputDirectory.resolve("Cours 12.1 - 5 - Melody exercise.pdf"));
        Files.createFile(inputDirectory.resolve("Cours 8.2 - 2 - Harmony fallback.pdf"));
        Files.createFile(inputDirectory.resolve("Cours C41 - 0 - Contrepoint opening.pdf"));
        Files.createFile(inputDirectory.resolve("Cours C41 - 5 - Contrepoint exercise.pdf"));
        Files.createFile(inputDirectory.resolve("Cours A41 - 0 - Arrangement opening.pdf"));
        Files.createFile(inputDirectory.resolve("Cours A41 - 5 - Arrangement exercise.pdf"));
        Files.createFile(inputDirectory.resolve("Cours C55 - 5 - Missing title.pdf"));
        Files.createFile(inputDirectory.resolve("Cours A1 - 0 - Arrangement.pdf"));

        Control.main(new String[]{inputDirectory.toString()});

        assertFalse(Files.exists(outputDirectory.resolve("stale.html")));
        String home = readGenerated("home.html");
        assertTrue(home.contains("Polyphonies"));
        assertTrue(home.contains("Mélodie"));
        assertTrue(home.contains("Harmonie"));
        assertTrue(home.contains("Contrepoint"));
        assertTrue(home.contains("Arrangement"));
        assertTrue(home.contains("href=\"" + Control.getRootSite() + "CONTREPOINT.html\">"));
        assertTrue(home.contains("href=\"" + Control.getRootSite() + "ARRANGEMENT.html\">"));

        String melodyDomain = readGenerated("MELODIE.html");
        assertTrue(melodyDomain.contains("12 - Melody"));
        String harmonyDomain = readGenerated("HARMONIE.html");
        assertTrue(harmonyDomain.contains("8 - Harmony fallback"));
        assertFalse(harmonyDomain.contains("55 - Titre à déterminer"));
        String contrepointDomain = readGenerated("CONTREPOINT.html");
        assertTrue(contrepointDomain.contains("41 - Contrepoint opening"));
        assertTrue(contrepointDomain.contains("55 - Titre à déterminer"));
        assertTrue(contrepointDomain.contains("CONTREPOINT55.html"));
        String arrangementDomain = readGenerated("ARRANGEMENT.html");
        assertTrue(arrangementDomain.contains("41 - Arrangement opening"));
        assertTrue(arrangementDomain.contains("1 - Arrangement"));
        assertTrue(arrangementDomain.contains("href=\"" + Control.getRootSite()
                + "ARRANGEMENT1.html\">"));

        String melodyCourse = readGenerated("MELODIE12.html");
        assertTrue(melodyCourse.contains("Cours 12.1 - 0 - Melody.pdf"));
        assertTrue(melodyCourse.contains("Cours 12.1 - 5 - Melody exercise.pdf"));

        String arrangementCourse = readGenerated("ARRANGEMENT1.html");
        assertTrue(arrangementCourse.contains("ARRANGEMENT - 1 - Arrangement"));
        assertTrue(arrangementCourse.contains("Cours A1 - 0 - Arrangement.pdf"));

        String contrepointCourse = readGenerated("CONTREPOINT55.html");
        assertTrue(contrepointCourse.contains("CONTREPOINT - 55 - Missing title"));

        String contrepointFortyOne = readGenerated("CONTREPOINT41.html");
        assertTrue(contrepointFortyOne.contains("Cours C41 - 0 - Contrepoint opening.pdf"));
        assertTrue(contrepointFortyOne.contains("Cours C41 - 5 - Contrepoint exercise.pdf"));
        String arrangementFortyOne = readGenerated("ARRANGEMENT41.html");
        assertTrue(arrangementFortyOne.contains("Cours A41 - 0 - Arrangement opening.pdf"));
        assertTrue(arrangementFortyOne.contains("Cours A41 - 5 - Arrangement exercise.pdf"));
    }

    private String readGenerated(String name) throws IOException {
        return Files.readString(inputDirectory.resolve("html").resolve(name));
    }
}
