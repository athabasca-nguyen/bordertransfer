import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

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

    // An error under a text box. It wraps early, so it fits under a narrow box and does not push the summary off the screen.
    static JLabel error(String words) {
        return make(words, 14, Look.RED, Font.BOLD, 250);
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

    // One line of the summary: a name on the left and a value on the right
    static JPanel pair(String left, String right) {
        JPanel panel = new JPanel(new BorderLayout(Look.px(16), 0));        // at least 16 pixels between them
        panel.setOpaque(false);
        panel.add(make(left, 14, Look.GREY, Font.PLAIN, 400), BorderLayout.WEST);
        panel.add(make(right, 14, Look.NAVY, Font.PLAIN, 400), BorderLayout.EAST);
        return panel;
    }

    // A small list with a thin border. The words go in as name, value, name, value, and so on.
    // For example: facts("From", "Saving", "To", "Leah Owens")
    static JPanel facts(String... items) {
        JPanel list = Layout.column();
        for (int i = 0; i < items.length; i += 2) {         // i goes 0, 2, 4, ... one jump for each pair
            JLabel name = bold(items[i], 14, Look.GREY);
            JLabel value = text(items[i + 1], 15, Look.NAVY);
            name.setPreferredSize(new Dimension(Look.px(150), name.getPreferredSize().height));     // same width, so the values line up
            Layout.add(list, Layout.row(name, value));
        }
        return box(list);
    }

    // Draws a thin border around something
    static JPanel box(JComponent inside) {
        JPanel panel = Layout.column(inside);
        panel.setBorder(new CompoundBorder(new LineBorder(Look.LINE), new EmptyBorder(6, 10, 6, 10)));
        return panel;
    }
}
