import java.awt.Color;
import java.awt.Font;
import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.plaf.basic.BasicButtonUI;

/**
 * Makes the buttons. Every button has a text, a shortcut letter (Alt + that letter) and an action.
 */
class Controls {

    // The most important button on a page, filled with dark blue
    static JButton mainButton(String text, char shortcut, Runnable action) {
        return makeButton(text, shortcut, true, action);
    }

    // Every other button, white with dark blue words
    static JButton button(String text, char shortcut, Runnable action) {
        return makeButton(text, shortcut, false, action);
    }

    private static JButton makeButton(String text, char shortcut, boolean filled, Runnable action) {
        JButton button = new JButton(text);
        button.setMnemonic(shortcut);
        flatStyle(button, filled);
        button.addActionListener(e -> action.run());
        return button;
    }

    // Gives a button the same flat look on Windows, Mac and Linux.
    static void flatStyle(AbstractButton button, boolean filled) {
        button.setUI(new BasicButtonUI());
        button.setBackground(filled ? Look.NAVY : Color.WHITE);
        button.setForeground(filled ? Color.WHITE : Look.NAVY);
        button.setFont(button.getFont().deriveFont(filled ? Font.BOLD : Font.PLAIN));
    }
}
