package catalog;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Catalog {
    private final ArrayList <CatalogElement> catalogElements;
    private static final Logger logger = LogManager.getLogger(Catalog.class);
    public Catalog() {
        catalogElements = new ArrayList<>();
    }

    public List<CatalogElement> getCatalogElements() {return catalogElements;}
    public void add(Path path, int courseNumber, Domain domain, String subject, int fileNumber, int tpNumber) {
        catalogElements.add(new CatalogElement(path, courseNumber,domain,subject,fileNumber,tpNumber));
    }

    public void add(CatalogElement catalogElement) {
        catalogElements.add(catalogElement);
    }

    public int getSize() {
        return catalogElements.size();
    }
    public Path getPath(int rank) {return catalogElements.get(rank).getPath();}
    public int getCourseNumber(int rank) {return catalogElements.get(rank).getCourseNumber();}
    public Domain getDomain(int rank) {return catalogElements.get(rank).getDomain();}
    public String getSubject(int rank) {return catalogElements.get(rank).getSubject();}
    public int getFileNumber(int rank) {return catalogElements.get(rank).getFileNumber();}
    public int getTpNumber(int rank) {return catalogElements.get(rank).getTpNumber();}

    public String toString(int i) {
        return catalogElements.get(i).toString();
    }

    public void dump() {
        for (CatalogElement c:catalogElements) {
            if (logger.isInfoEnabled()) {
                logger.info(c.toString());
            }
        }
    }

    public void sort() {
        Collections.sort(catalogElements);
    }
}
