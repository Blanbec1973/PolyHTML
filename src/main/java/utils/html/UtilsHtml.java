package utils.html;

public class UtilsHtml {

    public static String HOME_HARMONIE="<a href=\"C:/Users/heynerr/Downloads/Polyphonies/html/HARMONIE.html\"> <Div align=right>Home Harmonie</Div></a>";

private UtilsHtml() {
    throw new IllegalStateException("Utility class.");
}


    public static String buildEmbed(String src, String width, String height) {
        StringBuilder str = new StringBuilder();
        str.append("\t<embed src=\"");
        str.append(src);
        str.append("\" width=\"");
        str.append(width);
        str.append("\" height=\"");
        str.append(height);
        str.append("\" type=\"application/pdf\"/>");
        return str.toString();
    }


}
