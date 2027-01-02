import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.border.EmptyBorder;

/**
 * The pale blue box beside steps 1 to 3. It shows the full cost, so nobody has to remember the numbers.
 */
class SummaryBox {

    final JPanel panel = Layout.column();
    private final AppWindow app;
    private JLabel clock;                                           // how long the exchange rate is still good for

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
        String send = draft.sendCurrency();
        String receive = draft.receiveCurrency();

        // Show a dash until the typed amount makes sense
        String amount = send + " -";
        String total = send + " -";
        String gets = receive + " -";
        if (InputChecks.amountError(draft) == null) {
            amount = TextTools.money(send, draft.amountSent());
            total = TextTools.money(send, draft.totalTaken());
            gets = TextTools.money(receive, draft.recipientGets());
        }

        panel.removeAll();
        Layout.add(panel, Labels.bold("YOUR TRANSFER, " + send + " \u2192 " + receive, 15, Look.NAVY));   // \u2192 is an arrow
        Layout.add(panel, Labels.pair("You send", amount));
        Layout.add(panel, Labels.pair("Transfer fee", TextTools.money(send, Bank.FEE)));
        JPanel totalLine = totalLine(total);
        totalLine.setPreferredSize(totalLine(TextTools.money(send, Bank.LIMIT.add(Bank.FEE))).getPreferredSize());
        Layout.add(panel, totalLine);                               // always as wide as the biggest total, so the page does not move

        Layout.add(panel, new JSeparator());                        // a thin line
        Layout.add(panel, Labels.pair("Exchange rate", draft.rateText()));
        Layout.add(panel, Labels.pair("<b>Recipient gets</b>", "<b>" + gets + "</b>"));

        Layout.add(panel, new JSeparator());
        clock = new JLabel(app.quote.text());
        clock.setForeground(Look.NAVY);
        Layout.add(panel, clock);
        Layout.add(panel, Labels.pair("Estimated arrival", Bank.arrivalDate()));

        panel.revalidate();                                         // work out the new positions
        panel.repaint();                                            // then draw
    }

    // The last line, in bold
    private static JPanel totalLine(String total) {
        return Labels.pair("<b>Total taken from your account</b>", "<b>" + total + "</b>");
    }
}
