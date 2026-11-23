package GUI;

import Employee.Employee;
import java.awt.*;
import javax.swing.*;
import EmsManger.Authorise;
import EmsManger.EmsManager;

public class DashboardPanel extends JPanel {
    private final MainFrame mainFrame;
    private final EmsManager emsManager;
    private final Authorise authService;

    private final JLabel welcomeLabel;
    private final JTabbedPane tabbedPane;

    private final EmployeePanel employeePanel;
    private final EmployeeFormPanel employeeFormPanel;
    private final DepartmentPanel departmentPanel;

    public DashboardPanel(MainFrame mainFrame, EmsManager emsManager, Authorise authService) {
        this.mainFrame = mainFrame;
        this.emsManager = emsManager;
        this.authService = authService;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // Top Navigation & Welcome Bar (Lab Section 6.2)
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBorder(BorderFactory.createEmptyBorder(4, 4, 8, 4));

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        topBar.add(welcomeLabel, BorderLayout.WEST);

        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton logoutButton = new JButton("Logout");
        rightControls.add(logoutButton);
        topBar.add(rightControls, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // Main Tabs (Lab Section 6.1)
        tabbedPane = new JTabbedPane();
        employeePanel = new EmployeePanel(this, emsManager);
        employeeFormPanel = new EmployeeFormPanel(this, emsManager);
        departmentPanel = new DepartmentPanel(this, emsManager);

        tabbedPane.addTab("Employees (View / Search / Delete)", employeePanel);
        tabbedPane.addTab("Add / Update Employee", employeeFormPanel);
        tabbedPane.addTab("Manage Departments", departmentPanel);

        add(tabbedPane, BorderLayout.CENTER);

        // Logout Listener (Lab Section 6.2)
        logoutButton.addActionListener(e -> handleLogout());
    }

    public void onEnterDashboard() {
        String user = authService.getCurrentUser();
        welcomeLabel.setText("Welcome, " + (user != null ? user : "Admin") + "!");
        refreshAllData();
        tabbedPane.setSelectedIndex(0);
    }

    public void refreshAllData() {
        employeePanel.refreshDepartmentFilter();
        employeePanel.refreshTable();
        employeeFormPanel.refreshDepartments();
        departmentPanel.refreshTable();
    }

    public void openEditEmployeeForm(Employee employee) {
        employeeFormPanel.loadEmployeeForEdit(employee);
        tabbedPane.setSelectedIndex(1); // Switch straight to the Add/Update tab
    }

    public void switchToEmployeesTab() {
        refreshAllData();
        tabbedPane.setSelectedIndex(0);
    }

    private void handleLogout() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            authService.logout();
            mainFrame.showLogin();
        }
    }
}