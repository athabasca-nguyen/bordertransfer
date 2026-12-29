import java.awt.Color;
import java.awt.Font;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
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
        focusRing(button);
    }

    // Puts a small grey title above a control, such as a text box
    static JPanel withTitle(String title, char shortcut, JComponent control) {
        JLabel label = new JLabel(title);
        label.setForeground(Look.GREY);
        label.setFont(label.getFont().deriveFont(Font.BOLD));
        label.setDisplayedMnemonic(shortcut);
        label.setLabelFor(control);                                 // Alt + the letter jumps to the control
        return Layout.column(label, control);
    }

    // The usual case: the ring is drawn on the control itself
    static void focusRing(JComponent control) {
        focusRing(control, control);
    }

    // A thick orange ring shows where the keyboard is.
    // "control" is the part the keyboard moves to, "drawOn" is the part that gets the ring.
    static void focusRing(JComponent control, JComponent drawOn) {
        Border space = new EmptyBorder(Look.px(6), Look.px(10), Look.px(6), Look.px(10));

        // Both borders are 3 pixels thick (2 empty + 1 line, or 3 orange), so nothing jumps
        Border thinLine = new CompoundBorder(new EmptyBorder(2, 2, 2, 2), new LineBorder(Look.LINE));
        Border normal = new CompoundBorder(thinLine, space);
        Border orange = new CompoundBorder(new LineBorder(Look.FOCUS, 3), space);

        drawOn.setBorder(normal);

        // Runs when the keyboard arrives at the control, or leaves it
        control.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                drawOn.setBorder(orange);
            }

            @Override
            public void focusLost(FocusEvent e) {
                drawOn.setBorder(normal);
            }
        });
    }
}
