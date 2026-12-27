import javax.swing.SwingUtilities;

public class BorderTransfer {
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new AppWindow().setVisible(true));
    }
}