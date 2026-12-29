import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * The page where you type the amount and send it
 */
class AmountScreen {

    private final AppWindow app;                                    // the main window
    private final Transfer draft;                                   // the transfer being created

    AmountScreen(AppWindow app) {
        this.app = app;
        this.draft = app.draft;
    }

    JComponent build() {
        JPanel form = Layout.column(Labels.bold("How much do you want to send?", 24, Look.NAVY));

        Layout.add(form, new JLabel("From: " + draft.from));
        Layout.add(form, new JLabel("Amount to send, in USD"));
        JTextField amountBox = new JTextField(16);                  // 16 letters wide
        Controls.focusRing(amountBox);
        Layout.add(form, amountBox);
        Layout.add(form, Labels.text("For example 250.00. Fee " + TextTools.money("USD", Bank.FEE) + ". Limit "
                + TextTools.money("USD", Bank.LIMIT) + " for each transfer.", 13, Look.GREY));

        JButton sendButton = Controls.mainButton("Send", 'S', () -> send(amountBox.getText()));
        Layout.add(form, Layout.row(sendButton));
        return form;
    }

    // Runs when the Send button is pressed.
    private void send(String typed) {
        draft.amount = typed;
        String problem = InputChecks.amountError(draft);
        if (problem == null && !InputChecks.enoughMoney(draft)) problem = "There is not enough money in this account.";
        if (problem != null) {
            Dialogs.message(app, "Please check the amount", problem);
            return;                                                 // nothing is sent
        }
        draft.reference = app.bank.newReference();
        app.bank.send(draft);
        Dialogs.message(app, draft.reference + " is " + draft.status, "You sent " + TextTools.money("USD", draft.amountSent()) + "."
                + "<br>Total taken: " + TextTools.money("USD", draft.totalTaken())
                + "<br><br>" + Status.meaning(draft.status));
        app.draft = app.newDraft();                                 // ready for the next transfer
        app.render();
    }
}
