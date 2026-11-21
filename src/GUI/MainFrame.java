package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import EmsManger.Authorise;
import EmsManger.EmsManager;
import javax.swing.ImageIcon;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.JToggleButton;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {
    public static final String LOGIN_CARD = "LOGIN";
    public static final String DASHBOARD_CARD = "DASHBOARD";

    private final EmsManager emsManager;
    private final Authorise authService;
    private boolean isDarkMode = false;
    private final CardLayout cardLayout;
    private final JPanel containerPanel;
    private final JPanel topBar;
    private final LoginPanel loginPanel;
    private final DashboardPanel dashboardPanel;

    public MainFrame( EmsManager emsManager, Authorise authService) {
        JToggleButton themeBtn = new JToggleButton("Dark Mode");
        themeBtn.setFocusable(false);
        themeBtn.addActionListener(e -> {
            isDarkMode = !isDarkMode;
            if (isDarkMode) {
                FlatDarkLaf.setup();
                themeBtn.setText("Light Mode");
            } else {
                FlatLightLaf.setup();
                themeBtn.setText("Dark Mode");
            }
            FlatLaf.updateUI();
        });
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

        topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        topBar.add(themeBtn);
        topBar.setVisible(false);

        setLayout(new BorderLayout());
        add(topBar, BorderLayout.NORTH);
        add(containerPanel, BorderLayout.CENTER);
        showLogin();
    }

    public void showLogin() {
        topBar.setVisible(false);
        loginPanel.clearFields();
        cardLayout.show(containerPanel, LOGIN_CARD);
    }

    public void showDashboard() {
        if (!authService.isLoggedIn()) {
            showLogin();
            return;
        }
        topBar.setVisible(true);
        dashboardPanel.onEnterDashboard();
        cardLayout.show(containerPanel, DASHBOARD_CARD);
    }
}