package utils.typefile;

import org.apache.commons.io.FilenameUtils;

import java.io.File;

public class UtilTypeFile implements ITypeFile {

    @Override
    public TypeFile calculateTypeFile(File f) {
        return null;
    }

    @Override
    public boolean isPDF(File f) {
        return (FilenameUtils.getExtension(f.getName()).equalsIgnoreCase("pdf"));
    }

    @Override
    public boolean isWord(File f) {
        return false;
    }

    @Override
    public boolean isJPEG(File f) {
        return false;
    }
}
