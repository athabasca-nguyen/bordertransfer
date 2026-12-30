import javax.swing.Box;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The "Send money" page. It picks which step to show.
 * Steps 1 to 3 also get a step bar at the top.
 */
class SendScreen {

    private final AppWindow app;                                    // the main window

    SendScreen(AppWindow app) {
        this.app = app;
    }

    JComponent build() {
        if (app.step == AppWindow.RESULT) return new ResultScreen(app).build();

        JComponent screen;
        if (app.step == AppWindow.AMOUNT) screen = new AmountScreen(app).build();
        else if (app.step == AppWindow.RECIPIENT) screen = new RecipientScreen(app).build();
        else screen = new ReviewScreen(app).build();
        return Layout.column(stepBar(), screen);
    }

    // Shows where you are, what is done and what is left
    private JPanel stepBar() {
        String[] names = {"Amount", "Recipient", "Review"};
        JPanel bar = Layout.row();

        for (int number = 1; number <= 3; number++) {
            String text = "0" + number + " " + names[number - 1];               // the list starts at 0, so step 1 is names[0]
            if (number < app.step) text = text + " \u2713";                     // \u2713 is a check mark

            if (number == app.step) bar.add(Labels.bold("<u>" + text + "</u>", 16, Look.NAVY));     // you are here
            else bar.add(Labels.text(text, 16, Look.GREY));

            bar.add(Box.createHorizontalStrut(Look.px(18)));                    // an empty gap
        }
        return bar;
    }
}
