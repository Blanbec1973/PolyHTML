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
    void buildsHomeDomainAndCoursePagesIncludingLoadedArrangement() throws IOException {
        Path outputDirectory = Files.createDirectory(inputDirectory.resolve("html"));
        Files.writeString(outputDirectory.resolve("stale.html"), "stale output");
        Files.createFile(inputDirectory.resolve("Cours 12.1 - 0 - Melody.pdf"));
        Files.createFile(inputDirectory.resolve("Cours 12.1 - 5 - Melody exercise.pdf"));
        Files.createFile(inputDirectory.resolve("Cours 8.2 - 2 - Harmony fallback.pdf"));
        Files.createFile(inputDirectory.resolve("Cours A1 - 0 - Arrangement.pdf"));

        Control.main(new String[]{inputDirectory.toString()});

        assertFalse(Files.exists(outputDirectory.resolve("stale.html")));
        String home = readGenerated("home.html");
        assertTrue(home.contains("Polyphonies"));
        assertTrue(home.contains("Mélodie"));
        assertTrue(home.contains("Harmonie"));

        String melodyDomain = readGenerated("MELODIE.html");
        assertTrue(melodyDomain.contains("12 - Melody"));
        String harmonyDomain = readGenerated("HARMONIE.html");
        assertTrue(harmonyDomain.contains("8 - Harmony fallback"));

        String melodyCourse = readGenerated("MELODIE12.html");
        assertTrue(melodyCourse.contains("Cours 12.1 - 0 - Melody.pdf"));
        assertTrue(melodyCourse.contains("Cours 12.1 - 5 - Melody exercise.pdf"));

        String arrangementCourse = readGenerated("ARRANGEMENT1.html");
        assertTrue(arrangementCourse.contains("ARRANGEMENT - 1 - Arrangement"));
        assertTrue(arrangementCourse.contains("Cours A1 - 0 - Arrangement.pdf"));
    }

    private String readGenerated(String name) throws IOException {
        return Files.readString(inputDirectory.resolve("html").resolve(name));
    }
}
