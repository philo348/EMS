package GUI;
import com.formdev.flatlaf.FlatLightLaf;
import EmsManger.Authorise;
import EmsManger.EmsManager;
import EmsManger.FileHandler; 
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class EMS {
    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            FileHandler fileHandler = new FileHandler();
            Authorise authorise = new Authorise();

            EmsManager emsManager = new EmsManager(fileHandler, authorise);
            MainFrame mainFrame = new MainFrame(emsManager, authorise);

            mainFrame.setVisible(true);
        });
    }
}