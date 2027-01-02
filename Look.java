import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;

/**
 * The colours and the text size for the whole program
 */
class Look {

    static final Color NAVY = new Color(0x17375E);          // titles
    static final Color PALE = new Color(0xEEF3F9);          // the background of the summary
    static final Color GREY = new Color(0x4A5560);          // hints and questions
    static final Color LINE = new Color(0x8A97A6);          // thin borders
    static final Color FOCUS = new Color(0xD35400);         // the orange ring
    static final Color RED = new Color(0xB00020);           // errors

    // The text size: 100 is normal, 200 is twice as big.
    static int percent = 100;

    // Makes a size grow with the text. For example, px(15) is 15 at 100 and 30 at 200.
    static int px(int size) {
        return size * percent / 100;
    }

    // Swing keeps a list of default fonts for buttons, boxes and so on. This changes all of them.
    static void useTextSizeEverywhere() {
        FontUIResource font = new FontUIResource(new Font(Font.SANS_SERIF, Font.PLAIN, px(15)));

        // Loop over a copy of the names, because the list changes while we work
        for (Object name : new ArrayList<>(UIManager.getDefaults().keySet())) {
            if (name.toString().endsWith(".font")) UIManager.put(name, font);
        }
    }
}
