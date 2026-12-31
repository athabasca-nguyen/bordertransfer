import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Makes the text boxes. Each box has a short name called a key, for example "amount".
 */
class Form {

    // The round dot that hides a letter
    private static final char DOT = '\u2022';

    // The key of a box and the message to show under it. Empty when everything is fine.
    final Map<String, String> errors = new LinkedHashMap<>();

    // The key and the control, in the order they were put on the page
    private final Map<String, JComponent> fields = new LinkedHashMap<>();

    // A title, a text box and, if needed, the error right under it. "save" is the code that stores the typed text.
    JPanel textBox(String key, String title, String value, char shortcut, Consumer<String> save) {
        JTextField box = new JTextField(value, 16);                 // at least 16 letters wide
        JPanel panel = prepare(key, title, box, shortcut, save);
        addErrorMessage(key, box, panel);
        return panel;
    }

    // The same as textBox, but the text is hidden behind dots until "Show account number" is ticked
    JPanel secretBox(String key, String title, String value, char shortcut, Consumer<String> save) {
        JPasswordField box = new JPasswordField(value, 16);
        JPanel panel = prepare(key, title, box, shortcut, save);

        JCheckBox show = new JCheckBox("Show account number");
        show.setOpaque(false);                                      // let the page colour show through
        show.addActionListener(e -> {
            if (show.isSelected()) box.setEchoChar((char) 0);       // 0 means "do not hide"
            else box.setEchoChar(DOT);
        });
        box.setEchoChar(DOT);
        Layout.add(panel, show);

        addErrorMessage(key, box, panel);
        return panel;
    }

    // Saves the text after every key, then adds the orange ring and the title
    private JPanel prepare(String key, String title, JTextField box, char shortcut, Consumer<String> save) {
        box.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {             // something was typed or pasted
                save.accept(box.getText());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {             // something was deleted
                save.accept(box.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {            // only the style changed, nothing to save
            }
        });
        Controls.focusRing(box);
        remember(key, box);
        return Controls.withTitle(title, shortcut, box);
    }

    // Adds the error under the box, if this box has one
    private void addErrorMessage(String key, JTextField box, JPanel panel) {
        if (!errors.containsKey(key)) return;
        String message = errors.get(key);
        Layout.add(panel, Labels.bold("\u26A0 " + message, 14, Look.RED));      // \u26A0 is a warning sign, so it is not marked by colour alone
        box.getAccessibleContext().setAccessibleDescription(message);           // read aloud by screen readers
    }

    // Writes down a control, so focusBestField() can find it later
    void remember(String key, JComponent control) {
        fields.put(key, control);
    }

    // Called before a new page is drawn
    void forgetFields() {
        fields.clear();
    }

    // Puts the cursor in the first box with a mistake, or in the first box of the page
    void focusBestField() {
        JComponent best = bestField();

        // invokeLater waits until the new page is ready. Only then can the cursor move there.
        if (best != null) SwingUtilities.invokeLater(() -> best.requestFocusInWindow());
    }

    // The first box with a mistake. If there are no mistakes, the first box. null if the page has none.
    private JComponent bestField() {
        if (fields.isEmpty()) return null;
        if (!errors.isEmpty()) {
            String firstError = errors.keySet().iterator().next();  // the errors are in the same order as the page
            if (fields.containsKey(firstError)) return fields.get(firstError);
        }
        return fields.values().iterator().next();
    }
}
