import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page where you type the amount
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

        Layout.add(form, app.form.textBox("amount", "Amount to send, in USD", draft.amount, 'A',
                typed -> draft.amount = typed));                    // saved after every key
        Layout.add(form, Labels.text("For example 250.00. Fee " + TextTools.money("USD", Bank.FEE) + ". Limit "
                + TextTools.money("USD", Bank.LIMIT) + " for each transfer.", 13, Look.GREY));

        JButton next = Controls.mainButton("Continue \u2192", 'C', () -> goOn());       // \u2192 is an arrow
        Layout.add(form, Layout.row(next));
        return form;
    }

    // Runs when Continue is pressed
    private void goOn() {
        String problem = InputChecks.amountError(draft);
        if (problem == null && !InputChecks.enoughMoney(draft)) problem = "There is not enough money in this account.";
        if (problem == null) app.go(AppWindow.RECIPIENT);
        else Dialogs.message(app, "Please check the amount", problem);
    }
}
