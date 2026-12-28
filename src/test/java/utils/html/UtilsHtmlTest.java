package utils.html;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UtilsHtmlTest {
    @Test
    void buildsPdfEmbedMarkupWithSuppliedSourceAndDimensions() {
        assertEquals("\t<embed src=\"documents/song.pdf\" width=\"1200\" "
                        + "height=\"600\" type=\"application/pdf\"/>",
                UtilsHtml.buildEmbed("documents/song.pdf", "1200", "600"));
    }
}
