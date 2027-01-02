import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The page that shows what the bank said
 */
class ResultScreen {

    private final AppWindow app;                                    // the main window
    private final Transfer transfer;                                // the transfer that was just sent
    private final String recipient;                                 // for example: Daniel Park, Canada, account ending 4567

    ResultScreen(AppWindow app) {
        this.app = app;
        this.transfer = app.draft;
        this.recipient = transfer.name + ", " + transfer.country() + ", account ending " + transfer.last4();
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
                Labels.facts(                                       // what happens next, in order
                        "Now: Accepted", "Your bank has the instruction.",
                        "Next: Processing", "It can no longer be cancelled.",
                        "Last: Completed", "The money has reached " + transfer.name + ". Estimated " + Bank.arrivalDate() + "."),
                Labels.facts(
                        "Total taken", totalTaken(),
                        "Recipient gets", TextTools.money(transfer.receiveCurrency(), transfer.recipientGets()),
                        "To", recipient),
                Layout.row(newTransferButton()));
    }

    // The amount plus the fee, for example: USD 255.00
    private String totalTaken() {
        return TextTools.money(transfer.sendCurrency(), transfer.totalTaken());
    }

    // Goes back to step 1 with an empty box
    private JButton newTransferButton() {
        return Controls.button("Start a new transfer", 'N', () -> app.startFresh());
    }
}
