package view;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class DocumentHTML {
    private static final Logger logger = LogManager.getLogger(DocumentHTML.class);
    String head;
    String body;

    public void buildHead(String title) {
        head = "<!doctype html>\n" +
                "<html lang=\"fr\">\n" +
                "<head>\n" +
                "\t<meta charset=\"utf-8\">\n" +
                "\t<title>"+title+"</title>\n" +
                "</head>\n";
    }

    public void buildBody(String body) {
        this.body = "<body>\n"+body+"\n</body>\n";
    }

    public void saveToFile(File f) {
        try {
            FileWriter fw = new FileWriter(f.getAbsoluteFile());
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("<html>"+head+body+"</html>");
            bw.close();
        } catch (IOException e) {
            logger.error(e.getMessage());
            System.exit(-1);
        }
    }


}
