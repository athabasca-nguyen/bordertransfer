import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * Layout helpers for the BorderTransfer program
 */
class Layout {

    // Top to bottom, and every item is as wide as the column.
    static JPanel column(JComponent... items) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        for (JComponent item : items) add(panel, item);
        return panel;
    }

    // Adds one more item to the bottom of a column.
    static void add(JPanel column, JComponent item) {
        GridBagConstraints place = new GridBagConstraints();
        place.gridx = 0;                                    
        place.gridy = GridBagConstraints.RELATIVE;          
        place.weightx = 1;                                  
        place.anchor = GridBagConstraints.NORTHWEST;        
        place.fill = GridBagConstraints.HORIZONTAL;         
        place.insets = new Insets(4, 0, 4, 0);             
        column.add(item, place);
    }
}
