import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page where you check everything before the money is sent
 */
class ReviewScreen {

    private final AppWindow app;                                    // the main window
    private final Transfer draft;                                   // the transfer being created

    ReviewScreen(AppWindow app) {
        this.app = app;
        this.draft = app.draft;
    }

    JComponent build() {
        // One reference for each transfer. Coming back to this page does not make a second one.
        if (draft.reference == null) draft.reference = app.bank.newReference();

        JPanel form = Layout.column(
                Labels.bold("Check everything, then send", 24, Look.NAVY),
                Labels.facts(
                        "From", draft.from.shortName(),
                        "To", draft.name,
                        "Reference", draft.reference));

        JButton changeAmount = Controls.button("Change amount", 'A', () -> app.go(AppWindow.AMOUNT));

        // The button says how much will leave the account
        String total = TextTools.money("USD", draft.totalTaken());
        Layout.add(form, Layout.row(
                changeAmount,
                Controls.button("Change recipient", 'R', () -> app.go(AppWindow.RECIPIENT)),
                Controls.mainButton("Send " + total + " \u2192", 'S', () -> send())));         // \u2192 is an arrow
        return form;
    }

    // Runs when Send is pressed
    private void send() {
        app.bank.send(draft);
        app.go(AppWindow.RESULT);                                   // show the answer on its own page
    }
}
