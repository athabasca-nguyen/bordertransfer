import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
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
        JTextField amountBox = new JTextField(16);                  // 16 letters wide
        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> send(amountBox.getText()));

        JPanel body = Layout.column(
                Labels.bold("BorderTransfer", 22, Look.NAVY),
                new JLabel("From: " + draft.from),
                Labels.text("How much do you want to send, in USD?", 16, Look.GREY),
                amountBox,
                sendButton);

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

    // Runs when the Send button is pressed.
    private void send(String typed) {
        draft.amount = typed;
        String problem = InputChecks.amountError(draft);
        if (problem == null && !InputChecks.enoughMoney(draft)) problem = "There is not enough money in this account.";
        if (problem != null) {
            Dialogs.message(this, "Please check the amount", problem);
            return;                                                 // nothing is sent
        }
        draft.reference = bank.newReference();
        bank.send(draft);
        Dialogs.message(this, draft.reference + " is " + draft.status, "You sent " + TextTools.money("USD", draft.amountSent()) + "."
                + "<br>Total taken: " + TextTools.money("USD", draft.totalTaken())
                + "<br><br>" + Status.meaning(draft.status));
        draft = newDraft();                                         // ready for the next transfer
        render();
    }

    // An empty transfer, paid from the first USD account
    private Transfer newDraft() {
        Transfer transfer = new Transfer();
        transfer.from = bank.firstAccount("USD");
        return transfer;
    }
}
