import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page where you type the amount
 */
class AmountScreen extends StepScreen {

    AmountScreen(AppWindow app) {
        super(app);                                                 // StepScreen keeps app and draft
    }

    @Override
    JComponent build() {
        JPanel form = Layout.column(Labels.bold("How much do you want to send?", 24, Look.NAVY));

        Layout.add(form, app.form.textBox("amount", "Amount to send, in USD", draft.amount, 'A', typed -> {
            draft.amount = typed;                                   // saved after every key
            app.summary.fill();                                     // and the cost box shows the new numbers
        }));
        Layout.add(form, Labels.text("For example 250.00. Fee " + TextTools.money("USD", Bank.FEE) + ". Limit "
                + TextTools.money("USD", Bank.LIMIT) + " for each transfer.", 13, Look.GREY));

        JButton next = Controls.mainButton("Continue \u2192", 'C', () -> {              // \u2192 is an arrow
            if (app.check(AppWindow.AMOUNT)) app.go(AppWindow.RECIPIENT);
        });
        return withSummary(form, next, startOverButton());
    }
}
