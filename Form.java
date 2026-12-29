import java.util.function.Consumer;

import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Makes the text boxes. Each box has a short name called a key, for example "amount".
 */
class Form {

    // A title with a text box under it. "save" is the code that stores the typed text.
    JPanel textBox(String key, String title, String value, char shortcut, Consumer<String> save) {
        JTextField box = new JTextField(value, 16);                 // at least 16 letters wide
        return prepare(key, title, box, shortcut, save);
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
        return Controls.withTitle(title, shortcut, box);
    }
}
