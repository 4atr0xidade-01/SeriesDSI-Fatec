package series;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Series {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Nao foi possivel aplicar o tema nativo: " + e.getMessage());
        }

        SwingUtilities.invokeLater(ScreenHome::new);
    }
}
