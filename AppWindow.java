import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * The main window of the BorderTransfer program. 
 */
class AppWindow extends JFrame {

    AppWindow() {
        super("BorderTransfer (demo - no real money)");             // title bar
        setSize(1120, 760);
        setLocationRelativeTo(null);                                // the middle of the monitor

        setDefaultCloseOperation(EXIT_ON_CLOSE);                    // the X ends the whole program

        render();
    }

    void render() {
        JLabel body = new JLabel("BorderTransfer");

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(Color.WHITE);
        page.add(body, BorderLayout.NORTH);                         // Keeps components at the top

        setContentPane(page);
        revalidate();                                               
        repaint();                                                  
    }
}
