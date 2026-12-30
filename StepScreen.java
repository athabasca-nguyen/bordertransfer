import javax.swing.JButton;
import javax.swing.JComponent;

/**
 * The parts that steps 1 to 3 share: the draft and the "Start over" button.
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
}
