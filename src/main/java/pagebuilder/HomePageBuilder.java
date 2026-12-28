package pagebuilder;

import control.Control;
import view.DocumentHTML;

import java.io.File;

public class HomePageBuilder implements BuildPageStrategy {

    @Override
    public void buildPage(Object o) {
        DocumentHTML documentHTML = new DocumentHTML();
        documentHTML.buildHead(o.toString());
        String str = "\t<H1>" + o + "</H1>\n" +
                "<a href=\"" + Control.getRootSite() + "melodie.html\"" +
                "\t<p><H2>Mélodie</H2></p></a>\n" +
                "<a href=\"" + Control.getRootSite() + "harmonie.html\"" +
                "\t<p><H2>Harmonie</H2></p></a>\n";
        documentHTML.buildBody(str);
        documentHTML.saveToFile(new File(Control.getRootSite()+"home.html"));
    }
}
