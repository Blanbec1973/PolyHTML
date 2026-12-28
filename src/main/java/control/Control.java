package control;

import catalog.Catalog;
import catalog.CatalogFactory;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import view.View;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class Control {
    private static final Logger logger = LogManager.getLogger(Control.class);
    private static String rootSite;
    private static String rootResources;

    public static void main(String[] args) throws IOException {
        rootResources = args[0]+"/";
        rootSite = args[0]+"/html/";
        new Control(args[0]);
    }

    Control(String path) throws IOException {
        initTargetDirectory(path);
        Catalog catalog = new Catalog();

        new CatalogFactory(catalog, Objects.requireNonNull(new File(path).listFiles()));
        catalog.sort();

        logger.info("Catalog size : {}",catalog.getSize());

        View view = new View(catalog);
        view.buildSite();

        if (logger.isDebugEnabled()) {
            catalog.dump();
        }
    }

    private void initTargetDirectory(String path) throws IOException {
        File targetDirectory = new File(path+"/html");

        if (targetDirectory.exists()) {
            FileUtils.cleanDirectory(targetDirectory);
        }
        else {
            if(targetDirectory.mkdir()) logger.info("Directory {} created.",targetDirectory);
        }
    }

    public static String getRootSite()  {
        return Control.rootSite;
    }

    public static String getRootResources() { return rootResources; }
}
