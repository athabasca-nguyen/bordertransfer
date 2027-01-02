import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page where you check everything before the money is sent
 */
class ReviewScreen extends StepScreen {

    ReviewScreen(AppWindow app) {
        super(app);                                                 // StepScreen keeps app and draft
    }

    @Override
    JComponent build() {
        // One reference for each transfer. Coming back to this page does not make a second one.
        if (draft.reference == null) draft.reference = app.bank.newReference();

        JPanel form = Layout.column(
                Labels.bold("Check everything, then send", 24, Look.NAVY),
                Labels.facts(
                        "From", draft.from.shortName(),
                        "To", draft.name + ", " + draft.country() + ", account ..." + draft.last4(),
                        "Reference", draft.reference),
                Labels.box(Labels.text("Only the number format was checked. Make sure this is " + draft.name
                        + "'s account.", 14, Look.NAVY)));

        // The keyboard starts on "Change amount", not on Send, so nobody sends by accident
        JButton changeAmount = Controls.button("Change amount", 'A', () -> app.go(AppWindow.AMOUNT));
        app.form.remember("changeAmount", changeAmount);

        // The button says how much will leave the account
        String total = TextTools.money(draft.sendCurrency(), draft.totalTaken());
        return withSummary(form,
                changeAmount,
                Controls.button("Change recipient", 'R', () -> app.go(AppWindow.RECIPIENT)),
                startOverButton(),
                Controls.mainButton("Send " + total + " \u2192", 'S', () -> send()));          // \u2192 is an arrow
    }

    // Runs when Send is pressed. Both steps are checked one last time before any money leaves.
    private void send() {
        if (!app.check(AppWindow.AMOUNT)) {                         // is the amount still fine?
            app.step = AppWindow.AMOUNT;
            app.render();                                           // not go(), because go() clears the messages
        } else if (!app.check(AppWindow.RECIPIENT)) {               // are the account and the recipient still fine?
            app.step = AppWindow.RECIPIENT;
            app.render();
        } else {
            app.bank.send(draft);
            app.go(AppWindow.RESULT);                               // show the answer on its own page
        }
    }
}
