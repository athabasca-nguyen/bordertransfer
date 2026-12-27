import javax.swing.JFrame;

/**
 * The main window of the BorderTransfer program. 
 */
class AppWindow extends JFrame {

    AppWindow() {
        super("BorderTransfer (demo - no real money)");             // title bar
        setSize(1120, 760);
        setLocationRelativeTo(null);                                // the middle of the monitor

        setDefaultCloseOperation(EXIT_ON_CLOSE);                    // the X ends the whole program
    }
}
