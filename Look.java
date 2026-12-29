import java.awt.Color;

/**
 * The colours and the text size for the whole program
 */
class Look {

    static final Color NAVY = new Color(0x17375E);          // titles
    static final Color GREY = new Color(0x4A5560);          // hints and questions

    // The text size: 100 is normal, 200 is twice as big.
    static int percent = 100;

    // Makes a size grow with the text. For example, px(15) is 15 at 100 and 30 at 200.
    static int px(int size) {
        return size * percent / 100;
    }
}
