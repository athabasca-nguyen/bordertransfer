import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

/**
 * Puts words on the screen
 */
class Labels {

    // Normal text
    static JLabel text(String words, int size, Color color) {
        return make(words, size, color, Font.PLAIN);
    }

    // Bold text, for titles and warnings
    static JLabel bold(String words, int size, Color color) {
        return make(words, size, color, Font.BOLD);
    }

    private static JLabel make(String words, int size, Color color, int style) {
        Font font = new Font(Font.SANS_SERIF, style, Look.px(size));

        JLabel label = new JLabel(words);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }
}
