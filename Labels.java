import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

/**
 * Puts words on the screen
 */
class Labels {

    // Normal text
    static JLabel text(String words, int size, Color color) {
        return make(words, size, color, Font.PLAIN, usualWidth());
    }

    // Bold text, for titles and warnings
    static JLabel bold(String words, int size, Color color) {
        return make(words, size, color, Font.BOLD, usualWidth());
    }

    // How wide a line can get before it wraps
    private static int usualWidth() {
        return 430;
    }

    // Makes a label. Long text wraps onto more lines, so it does not run off the screen.
    private static JLabel make(String words, int size, Color color, int style, int width) {
        Font font = new Font(Font.SANS_SERIF, style, Look.px(size));

        // Measure only the words. Codes such as <br> are not shown, so they do not count.
        String visibleWords = words.replaceAll("<[^>]+>", "");
        int length = new JLabel().getFontMetrics(font).stringWidth(visibleWords);
        boolean mustWrap = words.contains("<br>") || length > width * 1.3;      // Java draws 1 HTML pixel as 1.3 pixels

        String content = words;
        if (mustWrap) content = "<html><body style='width:" + width + "px'>" + words + "</body></html>";
        else if (words.contains("<")) content = "<html>" + words + "</html>";

        JLabel label = new JLabel(content);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }
}
