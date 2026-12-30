import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * The small boxes that pop up
 */
class Dialogs {

    // Asks a question with two buttons. True only if the "yes" button was pressed.
    // The "no" button is the default, so pressing Enter too fast does no harm.
    static boolean confirm(AppWindow app, String title, String text, String yes, String no) {
        Object[] choices = {yes, no};
        int picked = JOptionPane.showOptionDialog(app, words(title, text), title, JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, null, choices, no);
        return picked == 0;                                         // 0 is the "yes" button, closing the box gives -1
    }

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
