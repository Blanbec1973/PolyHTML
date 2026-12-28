package catalog;

import org.junit.jupiter.api.*;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CatalogTest {
    private Catalog catalog;

    @org.junit.jupiter.api.BeforeAll
    void setUp() {
        catalog = new Catalog();
    }
    @Test
    @Order(1)
    void add() {
        catalog.add(Path.of("toto.txt"), 10, Domain.HARMONIE, "Subject 1", 24, 2);
        catalog.add(Path.of("toto2.txt"), 15, Domain.MELODIE, "Subject 2", 14, 1);
        assertEquals("toto2.txt", catalog.getPath(1).toString());
        assertEquals(15, catalog.getCourseNumber(1));
        assertEquals(Domain.MELODIE, catalog.getDomain(1));
        assertEquals("Subject 2", catalog.getSubject(1));
        assertEquals(14, catalog.getFileNumber(1));
        assertEquals(1, catalog.getTpNumber(1));
    }

    @Test
    @Order(2)
    void getSize() {
        assertEquals(2,catalog.getSize());
    }


}