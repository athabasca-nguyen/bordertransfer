import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The parts that steps 1 to 3 share: the draft, the "Start over" button and the summary.
 * "abstract" means this class is never used alone. Each step extends it and writes its own build().
 */
abstract class StepScreen {

    final AppWindow app;                                            // the main window
    final Transfer draft;                                           // the transfer being created

    StepScreen(AppWindow app) {
        this.app = app;
        this.draft = app.draft;
    }

    // Draws the page
    abstract JComponent build();

    // Asks first, then clears everything and goes back to step 1
    JButton startOverButton() {
        return Controls.button("Start over", 'O', () -> app.startOver());
    }

    // Puts the form on the left, with its buttons under it, and the summary on the right.
    // "JComponent... buttons" means any number of buttons can be handed in.
    JPanel withSummary(JPanel form, JComponent... buttons) {
        app.summary = new SummaryBox(app);
        return Layout.sideBySide(Layout.column(form, Layout.row(buttons)), app.summary.panel);
    }
}
