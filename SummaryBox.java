import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * The pale blue box beside steps 1 to 3. It shows the full cost, so nobody has to remember the numbers.
 */
class SummaryBox {

    final JPanel panel = Layout.column();
    private final AppWindow app;

    SummaryBox(AppWindow app) {
        this.app = app;
        panel.setOpaque(true);                                      // paint the background colour
        panel.setBackground(Look.PALE);
        panel.setBorder(new EmptyBorder(14, 18, 14, 18));
        fill();
    }

    // Empties the box and writes every line again
    void fill() {
        Transfer draft = app.draft;

        // Show a dash until the typed amount makes sense
        String amount = "USD -";
        String total = "USD -";
        if (InputChecks.amountError(draft) == null) {
            amount = TextTools.money("USD", draft.amountSent());
            total = TextTools.money("USD", draft.totalTaken());
        }

        panel.removeAll();
        Layout.add(panel, Labels.bold("YOUR TRANSFER", 15, Look.NAVY));
        Layout.add(panel, Labels.pair("You send", amount));
        Layout.add(panel, Labels.pair("Transfer fee", TextTools.money("USD", Bank.FEE)));
        Layout.add(panel, Labels.pair("<b>Total taken from your account</b>", "<b>" + total + "</b>"));

        panel.revalidate();                                         // work out the new positions
        panel.repaint();                                            // then draw
    }
}
