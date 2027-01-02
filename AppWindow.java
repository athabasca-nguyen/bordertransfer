import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

/**
 * The main window of the BorderTransfer program. 
 */
class AppWindow extends JFrame {

    // The steps of sending money. A name is easier to read than a bare 1 or 4.
    static final int AMOUNT = 1;
    static final int RECIPIENT = 2;
    static final int REVIEW = 3;
    static final int RESULT = 4;

    Bank bank = new Bank();                                     // the demo bank
    Transfer draft = newDraft();                                // the transfer being created
    boolean inHistory = false;                                  // true: History page, false: Send money page
    int step = AMOUNT;                                          // which step of "Send money" is showing
    final Quote quote = new Quote();                            // the 2-minute promise on the exchange rate
    final Form form = new Form();                               // makes the text boxes
    SummaryBox summary;                                         // the cost box beside steps 1 to 3, null on other pages

    AppWindow() {
        super("BorderTransfer (demo - no real money)");             // title bar
        setSize(1140, 760);
        setMinimumSize(new Dimension(720, 560));                    // the window cannot get smaller than this
        setLocationRelativeTo(null);                                // the middle of the monitor

        setDefaultCloseOperation(EXIT_ON_CLOSE);                    // the X ends the whole program

        newQuote();
        render();
    }

    void render() {
        Look.useTextSizeEverywhere();

        JPanel top = Layout.row(
                Labels.bold("BorderTransfer", 22, Look.NAVY),
                pageButton("Send money", 'M', false),
                pageButton("History", 'H', true));

        form.forgetFields();                                        // the old text boxes are about to disappear
        summary = null;                                             // steps 1 to 3 make a new one
        JComponent screen;
        if (inHistory) screen = new HistoryScreen(this).build();
        else screen = new SendScreen(this).build();

        JPanel body = Layout.column(top, screen);
        body.setBorder(new EmptyBorder(12, 22, 22, 22)); 

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(Color.WHITE);
        page.add(body, BorderLayout.NORTH);                         // Keeps components at the top

        JScrollPane scroll = new JScrollPane(page);                 // adds scroll bars when the page is too big
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(24);         // makes the mouse wheel scroll faster
        setContentPane(scroll);
        revalidate();                                               
        repaint();                                                  

        form.focusBestField();
    }

    // Goes to a step of "Send money"
    void go(int newStep) {
        step = newStep;
        inHistory = false;
        form.errors.clear();
        render();
    }

    // Checks what was typed on a step. True if everything is fine.
    // If something is wrong, the messages are drawn. Nothing that was typed is ever cleared.
    boolean check(int whichStep) {
        form.errors.clear();
        if (whichStep == AMOUNT) form.errors.putAll(InputChecks.checkAmountStep(draft));
        else form.errors.putAll(InputChecks.checkRecipientStep(draft));

        if (!form.errors.isEmpty()) render();
        return form.errors.isEmpty();
    }

    // One of the two buttons at the top: "Send money" or "History"
    private JButton pageButton(String text, char shortcut, boolean opensHistory) {
        JButton button = Controls.button(text, shortcut, () -> {
            inHistory = opensHistory;
            form.errors.clear();
            render();
        });

        // The page you are on has bold, underlined words, so it is not marked by colour alone
        if (inHistory == opensHistory) button.setText("<html><b><u>" + text + "</u></b></html>");
        return button;
    }

    // An empty transfer, paid from the first USD account
    private Transfer newDraft() {
        Transfer transfer = new Transfer();
        transfer.from = bank.firstAccount("USD");
        return transfer;
    }

    // Begins step 1 with this transfer, and with today's rate
    void beginWith(Transfer transfer) {
        draft = transfer;
        newQuote();
        go(AMOUNT);
    }

    // Begins step 1 with an empty box
    void startFresh() {
        beginWith(newDraft());
    }

    // Runs when "Start over" is pressed. It asks first, unless nothing was typed yet.
    void startOver() {
        if (draft.isEmpty() || Dialogs.confirm(this, "Start over?",
                "This clears the amount and the recipient details you typed.",
                "Clear and start over", "Keep my details")) {
            startFresh();
        }
    }

    // Gives the draft today's exchange rate for its direction, and starts a new 2-minute promise
    void newQuote() {
        quote.restart();
        draft.rate = bank.rate(draft.toCanada);
    }
}
