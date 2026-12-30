import javax.swing.JComponent;

/**
 * The "Send money" page. It picks which step to show.
 */
class SendScreen {

    private final AppWindow app;                                    // the main window

    SendScreen(AppWindow app) {
        this.app = app;
    }

    JComponent build() {
        if (app.step == AppWindow.RESULT) return new ResultScreen(app).build();
        if (app.step == AppWindow.RECIPIENT) return new RecipientScreen(app).build();
        if (app.step == AppWindow.REVIEW) return new ReviewScreen(app).build();
        return new AmountScreen(app).build();
    }
}
