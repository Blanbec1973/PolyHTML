package catalog;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CatalogElementTest {
    @Test
    void calculatesSortIndexesForExistingDomainsArrangementsAndContrepoint() {
        CatalogElement melody = element(12, Domain.MELODIE, 5);
        CatalogElement harmony = element(12, Domain.HARMONIE, 5);
        CatalogElement arrangement = element(2, Domain.ARRANGEMENT, 5);
        CatalogElement contrepoint = element(2, Domain.CONTREPOINT, 5);

        assertEquals(1205, melody.hashCode());
        assertEquals(1255, harmony.hashCode());
        assertEquals(25005, arrangement.hashCode());
        assertEquals(20005, contrepoint.hashCode());
        assertTrue(contrepoint.compareTo(arrangement) < 0);
        assertTrue(melody.compareTo(harmony) < 0);
    }

    @Test
    void comparesEqualityAndHashCodeByCalculatedIndex() {
        CatalogElement first = element(4, Domain.MELODIE, 2);
        CatalogElement sameIndex = element(4, Domain.MELODIE, 2);
        CatalogElement differentIndex = element(4, Domain.MELODIE, 3);

        assertEquals(first, sameIndex);
        assertEquals(first.hashCode(), sameIndex.hashCode());
        assertNotEquals(first, differentIndex);
        assertNotEquals(null, first);
        assertNotEquals("not a catalog element", first);
    }

    @Test
    void copiesAllFieldsFromAnotherElement() {
        CatalogElement source = new CatalogElement(Path.of("source.pdf"), 7,
                Domain.ARRANGEMENT, "Arrangement", 14, 1);
        source.calculateIndexFile();
        CatalogElement target = new CatalogElement(null, 0, null, null, 0, 0);

        target.setCatalogElement(source);

        assertEquals(source.getPath(), target.getPath());
        assertEquals(source.getCourseNumber(), target.getCourseNumber());
        assertEquals(source.getDomain(), target.getDomain());
        assertEquals(source.getSubject(), target.getSubject());
        assertEquals(source.getFileNumber(), target.getFileNumber());
        assertEquals(source.getTpNumber(), target.getTpNumber());
        assertEquals(source.hashCode(), target.hashCode());
    }

    private CatalogElement element(int course, Domain domain, int fileNumber) {
        CatalogElement element = new CatalogElement(Path.of("course.pdf"), course, domain,
                "Subject", fileNumber, 0);
        element.calculateIndexFile();
        return element;
    }
}
