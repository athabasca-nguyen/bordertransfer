import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page that shows what the bank said
 */
class ResultScreen {

    private final AppWindow app;                                    // the main window
    private final Transfer transfer;                                // the transfer that was just sent

    ResultScreen(AppWindow app) {
        this.app = app;
        this.transfer = app.draft;
    }

    JComponent build() {
        return acceptedPage();
    }

    // The bank said yes. "Accepted" and "delivered" are not the same, so the title says both.
    private JPanel acceptedPage() {
        String title = "\u2713 " + transfer.reference + " accepted - not delivered yet";      // \u2713 is a check mark

        return Layout.column(
                Labels.bold(title, 24, Look.NAVY),
                Labels.text(Status.meaning(transfer.status), 16, Look.NAVY),
                Layout.row(newTransferButton()));
    }

    // Goes back to step 1 with an empty box
    private JButton newTransferButton() {
        return Controls.button("Start a new transfer", 'N', () -> app.startFresh());
    }
}
