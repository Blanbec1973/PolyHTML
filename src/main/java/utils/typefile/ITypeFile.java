package utils.typefile;

import java.io.File;

public interface ITypeFile {

    TypeFile calculateTypeFile(File f);
    boolean isPDF(File f);
    boolean isWord(File f);
    boolean isJPEG(File f);


}
