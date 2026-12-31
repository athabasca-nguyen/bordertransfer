import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page where you type who gets the money
 */
class RecipientScreen extends StepScreen {

    RecipientScreen(AppWindow app) {
        super(app);                                                 // StepScreen keeps app and draft
    }

    @Override
    JComponent build() {
        JPanel form = Layout.column(Labels.bold("Who gets the money?", 24, Look.NAVY));

        Layout.add(form, app.form.textBox("name", "Recipient's full name", draft.name, 'N',
                typed -> draft.name = typed));                      // saved after every key

        // The account number is hidden while it is typed, because someone may be looking.
        String length = " (7 to 12 digits)";
        Layout.add(form, app.form.secretBox("accountNumber", "Account number" + length, draft.accountNumber, 'U',
                typed -> draft.accountNumber = typed));

        Layout.add(form, Layout.row(
                Controls.button("\u2190 Back", 'B', () -> app.go(AppWindow.AMOUNT)),                        // \u2190 is a left arrow
                Controls.mainButton("Continue to review \u2192", 'C', () -> {                               // \u2192 is an arrow
                    if (app.check(AppWindow.RECIPIENT)) app.go(AppWindow.REVIEW);
                }),
                startOverButton()));
        return form;
    }
}
