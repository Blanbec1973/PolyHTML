package pagebuilder;

import catalog.Catalog;
import catalog.CatalogElement;
import catalog.Domain;
import control.Control;
import view.DocumentHTML;

import java.io.File;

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
        int [] tabCourses = new int[1000];

        str.append("\t<H1>").append(this.domain).append("</H1>\n");

        for (CatalogElement o1 : catalog.getCatalogElements()) {
            if (o1.getFileNumber() == 0 && o1.getDomain() == this.domain) {
                String fileName = o1.getDomain().toString()+o1.getCourseNumber();
                str.append("<a href=\"").append(Control.getRootSite()).append(fileName).append(".html\"");
                str.append("\t<p>").append(o1.getCourseNumber()).append(" - ").append(o1.getSubject()).append("</p></a>\n");
                tabCourses[o1.getCourseNumber()]= o1.getCourseNumber();
            }
            if (o1.getFileNumber() ==2 && o1.getDomain() == this.domain &&
                    tabCourses[o1.getCourseNumber()] != o1.getCourseNumber()) {
                String fileName = o1.getDomain().toString()+o1.getCourseNumber();
                str.append("<a href=\"").append(Control.getRootSite()).append(fileName).append(".html\"");
                str.append("\t<p>").append(o1.getCourseNumber()).append(" - ").append(o1.getSubject()).append("</p></a>\n");
                tabCourses[o1.getCourseNumber()]= o1.getCourseNumber();
            }
        }

        documentHTML.buildBody(str.toString());
        documentHTML.saveToFile(new File(Control.getRootSite()+this.domain+".html"));

    }
}
