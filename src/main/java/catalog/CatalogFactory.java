package catalog;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.nio.file.Path;

public class CatalogFactory {
    private static final Logger logger = LogManager.getLogger(CatalogFactory.class);
    private final Catalog catalog;
    private CatalogElement catalogElement;

    public CatalogFactory(Catalog catalog, File[] files) {
        this.catalog = catalog;
        for(File item : files){
            if(item.isFile())
            {
                processFile(item.getName());
            }
            else if(item.isDirectory())
            {
                logger.info("Directory : {}", item.getName());
            }
        }

    }

    private void processFile(String fileName) {
        if (fileName.startsWith("Cours")) {
            logger.log(Level.DEBUG,"file {}", fileName);
            catalogElement = new CatalogElement(null,0,null,null,0,0);
            catalogElement.setFileNumber(calculateFileNumber(fileName));
            catalogElement.setPath(calculatePath(fileName));
            catalogElement.setCourseNumber(calculateCourseNumber(fileName));
            catalogElement.setDomain(calculateDomain(fileName));
            catalogElement.setSubject(calculateSubject(fileName));
            catalogElement.setTpNumber(calculateTpNumber());
            catalogElement.calculateIndexFile();
            catalog.add(catalogElement);

            if (logger.isDebugEnabled()) {
                logger.debug("Insert : {}", catalog.toString(catalog.getSize() - 1));
            }
        }
        else logger.info("Ignored file : {}", fileName);
    }


    private Path calculatePath(String fileName) {
        return Path.of(fileName);
    }
    private Domain calculateDomain(String fileName) {
        logger.log(Level.DEBUG, "calculateDomain : {}",fileName);
        int first = fileName.indexOf(".");
        int end = fileName.indexOf(" ",first);
        String temp = fileName.substring(first+1,end);
        String temp2= temp.trim();
        int temp3 = 0;
        try {
            temp3 = Integer.parseInt(temp2);
        } catch (NumberFormatException e) {
            logger.error( "{} - Error during parseInt : {}",e.getMessage(), fileName);
            System.exit(-1);
        }

        if (temp3 ==1)
            return Domain.MELODIE;
        else
            return Domain.HARMONIE;
    }
    private int calculateCourseNumber(String fileName) {
        logger.log(Level.DEBUG,"calculateCourseNumber : {}",fileName);
        int first = fileName.indexOf(" ")+1;
        int end = fileName.indexOf(".");
        String temp = fileName.substring(first,end);
        String temp2= temp.trim();
        return Integer.parseInt(temp2);
    }

    private int calculateTpNumber() {
        if (catalogElement.getFileNumber() < 10 )
            return 0;
        if (catalogElement.getFileNumber() < 15)
            return 1;
        if (catalogElement.getFileNumber() < 25)
            return 2;
        return 0;
    }

    private int calculateFileNumber(String fileName) {
        int result = 0;
        try {
            int first = fileName.indexOf("-")+1;
            int end = fileName.indexOf("-",first);
            String temp = fileName.substring(first, end);
            result = Integer.parseInt(temp.trim());
        } catch (Exception e) {
            logger.error(e.getMessage());
            System.exit(-1);
        }
        return result;
    }

    private String calculateSubject(String fileName) {
        int first = fileName.indexOf("-")+1;
        first = fileName.indexOf("-",first)+1;
        int end = fileName.indexOf(".",first);
        String temp = fileName.substring(first,end);
        return temp.trim();
    }

}
