import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * The main window of the BorderTransfer program. 
 */
class AppWindow extends JFrame {

    Bank bank = new Bank();                                     // the demo bank
    Transfer draft = newDraft();                                // the transfer being created

    AppWindow() {
        super("BorderTransfer (demo - no real money)");             // title bar
        setSize(1120, 760);
        setLocationRelativeTo(null);                                // the middle of the monitor

        setDefaultCloseOperation(EXIT_ON_CLOSE);                    // the X ends the whole program

        render();
    }

    void render() {
        JPanel body = Layout.column(
                Labels.bold("BorderTransfer", 22, Look.NAVY),
                new AmountScreen(this).build());

        // One line for each sent transfer
        for (Transfer transfer : bank.history) {
            Layout.add(body, new JLabel(transfer.date + ", " + transfer.reference + ", "
                    + TextTools.money("USD", transfer.totalTaken()) + ", " + transfer.status));
        }

        body.setBorder(new EmptyBorder(12, 22, 22, 22)); 

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(Color.WHITE);
        page.add(body, BorderLayout.NORTH);                         // Keeps components at the top

        setContentPane(page);
        revalidate();                                               
        repaint();                                                  
    }

    // An empty transfer, paid from the first USD account
    Transfer newDraft() {
        Transfer transfer = new Transfer();
        transfer.from = bank.firstAccount("USD");
        return transfer;
    }
}
