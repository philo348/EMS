package GUI;

import EmsManger.Authorise;
import EmsManger.EmsManager;
import EmsManger.FileHandler; // Change back to service.FileHandler if it is in the service package
import gui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class EMS {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to default Swing look and feel
        }

        SwingUtilities.invokeLater(() -> {
            FileHandler fileHandler = new FileHandler();
            Authorise authorise = new Authorise();

            EmsManager emsManager = new EmsManager(fileHandler, authorise);
            MainFrame mainFrame = new MainFrame(emsManager, authorise);

            mainFrame.setVisible(true);
        });
    }
}