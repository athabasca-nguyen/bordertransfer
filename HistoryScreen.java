import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * The History page: the transfers that were sent
 */
class HistoryScreen {

    private final AppWindow app;                                    // the main window

    HistoryScreen(AppWindow app) {
        this.app = app;
    }

    JComponent build() {
        JPanel page = Layout.column(Labels.bold("History", 24, Look.NAVY));
        if (app.bank.history.isEmpty()) Layout.add(page, Labels.text("Nothing has been sent yet.", 15, Look.GREY));

        // One line for each sent transfer
        for (Transfer transfer : app.bank.history) {
            Layout.add(page, new JLabel(transfer.date + ", " + transfer.reference + ", "
                    + TextTools.money(transfer.sendCurrency(), transfer.totalTaken()) + ", " + transfer.status));
        }
        return page;
    }
}
