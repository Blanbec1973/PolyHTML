package pagebuilder;

import catalog.Catalog;
import catalog.CatalogElement;
import catalog.Domain;
import control.Control;
import view.DocumentHTML;

import java.io.File;
import java.util.Map;
import java.util.TreeMap;

public class DomainPageBuilder implements BuildPageStrategy {
    private final Domain domain;

    public DomainPageBuilder(Domain domain) {
        this.domain = domain;
    }

    @Override
    public void buildPage(Object o) {
        Catalog catalog = (Catalog) o;
        DocumentHTML documentHTML = new DocumentHTML();
        documentHTML.buildHead(String.valueOf(this.domain));
        StringBuilder str = new StringBuilder();
        Map<Integer, CatalogElement> courses = new TreeMap<>();

        str.append("\t<H1>").append(this.domain).append("</H1>\n");

        for (CatalogElement element : catalog.getCatalogElements()) {
            if (element.getDomain() != this.domain) {
                continue;
            }

            CatalogElement selected = courses.get(element.getCourseNumber());
            if (selected == null || selectionPriority(element) > selectionPriority(selected)) {
                courses.put(element.getCourseNumber(), element);
            }
        }

        for (CatalogElement element : courses.values()) {
            String fileName = element.getDomain() + String.valueOf(element.getCourseNumber());
            String title = determineTitle(element);
            str.append("<a href=\"").append(Control.getRootSite()).append(fileName).append(".html\">\n");
            str.append("\t<p>").append(element.getCourseNumber()).append(" - ").append(title)
                    .append("</p></a>\n");
        }

        documentHTML.buildBody(str.toString());
        documentHTML.saveToFile(new File(Control.getRootSite()+this.domain+".html"));

    }

    private int selectionPriority(CatalogElement element) {
        if (element.getFileNumber() == 0) {
            return 2;
        }
        if (element.getFileNumber() == 2) {
            return 1;
        }
        return 0;
    }

    private String determineTitle(CatalogElement element) {
        if (element.getFileNumber() == 0 || element.getFileNumber() == 2) {
            return element.getSubject();
        }
        if (this.domain == Domain.CONTREPOINT) {
            return ContrepointConstants.COURSE_TITLES.getOrDefault(element.getCourseNumber(),
                    ContrepointConstants.TITLE_TO_BE_DETERMINED);
        }
        return "Titre à déterminer";
    }
}
