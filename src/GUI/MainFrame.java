package gui;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import EmsManger.Authorise;
import EmsManger.EmsManager;
import javax.swing.ImageIcon;

public class MainFrame extends JFrame {
    public static final String LOGIN_CARD = "LOGIN";
    public static final String DASHBOARD_CARD = "DASHBOARD";

    private final EmsManager emsManager;
    private final Authorise authService;

    private final CardLayout cardLayout;
    private final JPanel containerPanel;
    private final LoginPanel loginPanel;
    private final DashboardPanel dashboardPanel;

    public MainFrame( EmsManager emsManager, Authorise authService) {
        this.emsManager = emsManager;
        this.authService = authService;

        setTitle("Employee Management System (EMS)");
        setSize(950, 620);
        setMinimumSize(new java.awt.Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window on screen
        ImageIcon image = new ImageIcon(getClass().getResource("/images/alexandria.png"));
        setIconImage(image.getImage());
        
        cardLayout = new CardLayout();
        containerPanel = new JPanel(cardLayout);

        loginPanel = new LoginPanel(this, authService);
        dashboardPanel = new DashboardPanel(this, emsManager, authService);

        containerPanel.add(loginPanel, LOGIN_CARD);
        containerPanel.add(dashboardPanel, DASHBOARD_CARD);

        add(containerPanel);
        showLogin();
    }

    public void showLogin() {
        loginPanel.clearFields();
        cardLayout.show(containerPanel, LOGIN_CARD);
    }

    public void showDashboard() {
        if (!authService.isLoggedIn()) {
            showLogin();
            return;
        }
        dashboardPanel.onEnterDashboard();
        cardLayout.show(containerPanel, DASHBOARD_CARD);
    }
}
