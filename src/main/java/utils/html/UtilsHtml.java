package utils.html;

public class UtilsHtml {

    private UtilsHtml() {
    throw new IllegalStateException("Utility class.");
}


    public static String buildEmbed(String src, String width, String height) {
        return "\t<embed src=\"" +
                src +
                "\" width=\"" +
                width +
                "\" height=\"" +
                height +
                "\" type=\"application/pdf\"/>";
    }


}
