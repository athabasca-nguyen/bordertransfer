import java.awt.Color;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JComboBox;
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

        // After a failed check, say how many boxes need fixing
        int problems = app.form.errors.size();
        if (problems > 0) {
            String things = problems == 1 ? " thing" : " things";
            Layout.add(form, Labels.bold("\u26A0 " + problems + things + " to fix before review", 15, Look.RED));   // \u26A0 is a warning sign
        }

        Layout.add(form, accountList());
        if (!InputChecks.enoughMoney(draft)) Layout.add(form, notEnoughMoneyBox());
        Layout.add(form, app.form.textBox("name", "Recipient's full name", draft.name, 'N',
                typed -> draft.name = typed));                      // saved after every key

        Layout.add(form, bankNumberBoxes());

        // The account number is hidden while it is typed, because someone may be looking.
        String length = draft.toCanada ? " (7 to 12 digits)" : " (4 to 17 digits)";
        Layout.add(form, app.form.secretBox("accountNumber", "Account number" + length, draft.accountNumber, 'U',
                typed -> draft.accountNumber = typed));

        // Be honest about what the checks can and cannot do
        Layout.add(form, Labels.text("BorderTransfer only checks that these numbers have the right format. It cannot"
                + " confirm who owns the account, so copy them carefully.", 13, Look.GREY));

        return withSummary(form,
                Controls.button("\u2190 Back", 'B', () -> app.go(AppWindow.AMOUNT)),                        // \u2190 is a left arrow
                Controls.mainButton("Continue to review \u2192", 'C', () -> {                               // \u2192 is an arrow
                    if (app.check(AppWindow.RECIPIENT)) app.go(AppWindow.REVIEW);
                }),
                startOverButton());
    }

    // The drop-down list of accounts that can pay. Only accounts in the right currency are offered.
    private JPanel accountList() {
        List<Account> rightCurrency = app.bank.accountsIn(draft.sendCurrency());
        JComboBox<Account> list = new JComboBox<>(rightCurrency.toArray(new Account[0]));      // each line is the account's toString()
        list.setSelectedItem(draft.from);
        list.setBackground(Color.WHITE);
        Controls.focusRing(list);

        list.addActionListener(e -> {
            Account picked = (Account) list.getSelectedItem();
            if (picked != draft.from) {                             // picking the same account again changes nothing
                draft.from = picked;
                app.form.errors.clear();
                list.hidePopup();                                   // close the open list first, or drawing the page again fails
                app.render();
            }
        });
        app.form.remember("from", list);
        return Controls.withTitle("From your account", 'F', list);
    }

    // Shows what the account has and what the transfer needs, so nobody has to do the math
    private JPanel notEnoughMoneyBox() {
        String currency = draft.from.currency;
        return Labels.box(Labels.text("<b>\u26A0 Not enough money in this account</b>"                 // \u26A0 is a warning sign
                + "<br>This account has " + TextTools.money(currency, draft.from.balance)
                + "<br>This transfer needs " + TextTools.money(currency, draft.totalTaken())
                + "<br>Choose another account, or go back and send less.", 14, Look.RED));
    }

    // The boxes for the numbers that find the bank. Each country only shows the numbers it really uses.
    private JComponent bankNumberBoxes() {
        // The United States needs one number
        if (!draft.toCanada) {
            return app.form.textBox("bankCode", "Routing number (9 digits)", draft.bankCode, 'R',
                    typed -> draft.bankCode = typed);
        }

        // Canada needs two numbers, side by side
        JPanel pair = new JPanel(new GridLayout(1, 0, Look.px(16), 0));     // 1 row, with a gap between the boxes
        pair.setOpaque(false);
        // atTop keeps the boxes level when only one of them has an error
        pair.add(Layout.atTop(app.form.textBox("bankCode", "Institution number (3 digits)", draft.bankCode, 'I',
                typed -> draft.bankCode = typed)));
        pair.add(Layout.atTop(app.form.textBox("transit", "Transit number (5 digits)", draft.transit, 'T',
                typed -> draft.transit = typed)));
        return pair;
    }
}
