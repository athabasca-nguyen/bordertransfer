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

        Layout.add(form, Layout.row(
                Controls.button("\u2190 Back", 'B', () -> app.go(AppWindow.AMOUNT)),                        // \u2190 is a left arrow
                Controls.mainButton("Continue to review \u2192", 'C', () -> {                               // \u2192 is an arrow
                    if (app.check(AppWindow.RECIPIENT)) app.go(AppWindow.REVIEW);
                }),
                startOverButton()));
        return form;
    }
}
