package catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CatalogTest {
    private Catalog catalog;

    @BeforeEach
    void setUp() {
        catalog = new Catalog();
    }

    @Test
    void addsAndExposesCatalogElements() {
        Path path = Path.of("lesson.pdf");
        catalog.add(path, 12, Domain.MELODIE, "Subject", 14, 1);

        assertEquals(1, catalog.getSize());
        assertEquals(path, catalog.getPath(0));
        assertEquals(12, catalog.getCourseNumber(0));
        assertEquals(Domain.MELODIE, catalog.getDomain(0));
        assertEquals("Subject", catalog.getSubject(0));
        assertEquals(14, catalog.getFileNumber(0));
        assertEquals(1, catalog.getTpNumber(0));
        assertTrue(catalog.toString(0).contains("Subject"));
    }

    @Test
    void addsAnExistingElementAndSortsByCalculatedIndex() {
        CatalogElement later = element("later.pdf", 12, Domain.MELODIE, 0);
        CatalogElement earlier = element("earlier.pdf", 8, Domain.HARMONIE, 2);
        catalog.add(later);
        catalog.add(earlier);

        catalog.sort();

        assertSame(earlier, catalog.getCatalogElements().getFirst());
        assertSame(later, catalog.getCatalogElements().getLast());
        catalog.dump();
    }

    private CatalogElement element(String path, int course, Domain domain, int fileNumber) {
        CatalogElement element = new CatalogElement(Path.of(path), course, domain, "Subject",
                fileNumber, 0);
        element.calculateIndexFile();
        return element;
    }
}
