package utils.html;

public class UtilsHtml {

private UtilsHtml() {
    throw new IllegalStateException("Utility class.");
}


    public static String buildEmbed(String src, String width, String height) {
        StringBuilder str = new StringBuilder();
        str.append("<embed src=\"");
        str.append(src);
        str.append("\" width=\"");
        str.append(width);
        str.append("\" height=\"");
        str.append(height);
        str.append("\" type=\"application/pdf\"/>");
        return str.toString();
    }


}
