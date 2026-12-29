import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * The small boxes that pop up
 */
class Dialogs {

    // Shows a message with an OK button.
    static void message(AppWindow app, String title, String text) {
        JOptionPane.showMessageDialog(app, words(title, text), title, JOptionPane.PLAIN_MESSAGE);
    }

    // A bold title, an empty line, then the text. It wraps, so the box never gets too wide.
    private static JLabel words(String title, String text) {
        int width = Math.min(Look.px(330), 560);                    // grows with the text, up to 560
        return new JLabel("<html><body style='width:" + width + "px'>"
                + "<b>" + title + "</b><br><br>" + text + "</body></html>");
    }
}
