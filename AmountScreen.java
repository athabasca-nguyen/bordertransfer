import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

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

        Layout.add(form, Labels.bold("Direction", 15, Look.GREY));
        JToggleButton toCanada = directionButton("USD \u2192 CAD", true);                // \u2192 is an arrow
        JToggleButton toUnitedStates = directionButton("CAD \u2192 USD", false);
        Layout.add(form, Layout.row(toCanada, toUnitedStates));

        // The title names the currency, so nobody types the wrong kind of dollars
        String currency = draft.sendCurrency();
        Layout.add(form, app.form.textBox("amount", "Amount to send, in " + currency, draft.amount, 'A', typed -> {
            draft.amount = typed;                                   // saved after every key
            app.summary.fill();                                     // and the cost box shows the new numbers
        }));
        Layout.add(form, Labels.text("For example 250.00. Fee " + TextTools.money(currency, Bank.FEE) + ". Limit "
                + TextTools.money(currency, Bank.LIMIT) + " for each transfer.", 13, Look.GREY));

        JButton next = Controls.mainButton("Continue \u2192", 'C', () -> {
            if (app.check(AppWindow.AMOUNT)) app.go(AppWindow.RECIPIENT);
        });
        return withSummary(form, next, startOverButton());
    }

    // One of the two direction buttons. The chosen one is dark blue and has a check mark.
    private JToggleButton directionButton(String text, boolean toCanada) {
        boolean isChosen = draft.toCanada == toCanada;
        JToggleButton button = new JToggleButton(isChosen ? "\u2713 " + text : text, isChosen);      // \u2713 is a check mark
        Controls.flatStyle(button, isChosen);

        button.addActionListener(e -> {
            if (draft.toCanada != toCanada) changeDirection(toCanada);
            app.form.errors.clear();
            app.render();
        });
        return button;
    }

    // Turns the transfer around: the other currency, account and rate. The typed amount and name stay.
    private void changeDirection(boolean toCanada) {
        draft.toCanada = toCanada;

        // Bank numbers are different in each country, so the old ones are cleared
        draft.bankCode = "";
        draft.transit = "";
        draft.accountNumber = "";

        draft.from = app.bank.firstAccount(draft.sendCurrency());
        app.newQuote();
    }
}
