package pagebuilder;

import catalog.Catalog;
import catalog.CatalogElement;
import control.Control;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.html.UtilsHtml;
import view.DocumentHTML;

import java.io.File;

public class CoursePageBuilder implements BuildPageStrategy {
    private DocumentHTML documentHTML;
    private static final Logger logger = LogManager.getLogger(CoursePageBuilder.class);
    private final StringBuilder str = new StringBuilder(" ");
    @Override
    public void buildPage(Object o) {
        CatalogElement previousElement=new CatalogElement(null,0,null,null,0,0);
        for(CatalogElement c:((Catalog) o).getCatalogElements()) {
            if (logger.isDebugEnabled()) {
                logger.debug(c.toString());
            }
            if (areDifferentCourses(previousElement,c)) {
                if (previousElement.getCourseNumber() !=0)
                    writeDocument(previousElement);
                initializeDocument(c);
            }
            else {
                addElementInCurrentDocument(c);
            }
            
            previousElement.setCatalogElement(c);
        }
        writeDocument(previousElement);
    }

    private void writeDocument(CatalogElement c) {
        logger.debug("Writing document");
        documentHTML.buildBody(str.toString());
        documentHTML.saveToFile(new File(Control.getRootSite() + c.getDomain()+c.getCourseNumber()+".html"));
    }

    private void addElementInCurrentDocument(CatalogElement c) {
        logger.debug("Add document to current page.");
        if (c.getFileNumber() == 5 || c.getFileNumber() == 14 || c.getFileNumber() == 24) {
            str.append(UtilsHtml.buildEmbed(Control.getRootResources()+c.getPath().toString(),"1200","600"));
        }
    }

    private void initializeDocument(CatalogElement c) {
        logger.debug("initialise document");
        documentHTML = new DocumentHTML();
        documentHTML.buildHead(c.getDomain()+" - "+c.getSubject());
        str.setLength(0);
        str.append("\t<H1>").append(c.getDomain()).append(" - ").
                             append(c.getCourseNumber()).append(" - ").
                             append(c.getSubject()).append("</H1>\n");

        if (c.getFileNumber() == 0) {
            str.append(UtilsHtml.buildEmbed(Control.getRootResources()+c.getPath().toString(),"1200","600"));
        }

    }

    private boolean areDifferentCourses(CatalogElement previousElement, CatalogElement c) {
        return ((previousElement.getCourseNumber() != c.getCourseNumber()) ||
                (previousElement.getDomain() != c.getDomain()));
    }
}
