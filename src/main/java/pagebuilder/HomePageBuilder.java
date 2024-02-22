package pagebuilder;

import control.Control;
import view.DocumentHTML;

import java.io.File;

public class HomePageBuilder implements BuildPageStrategy {

    @Override
    public void buildPage(Object o) {
        DocumentHTML documentHTML = new DocumentHTML();
        documentHTML.buildHead(o.toString());
        StringBuilder str = new StringBuilder();
        str.append("\t<H1>"+o.toString()+"</H1>\n");
        str.append("<a href=\""+Control.getRootSite()+"melodie.html\"");
        str.append("\t<p><H2>Mélodie</H2></p></a>\n");
        str.append("<a href=\""+Control.getRootSite()+"harmonie.html\"");
        str.append("\t<p><H2>Harmonie</H2></p></a>\n");
        documentHTML.buildBody(str.toString());
        documentHTML.saveToFile(new File(Control.getRootSite()+"home.html"));
    }
}
