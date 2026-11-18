package gui;

import java.awt.*;
import javax.swing.*;
import EmsManger.Authorise;

public class LoginPanel extends JPanel {
    private final MainFrame mainFrame;
    private final Authorise authService;

    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JButton loginButton;
    private final JButton exitButton;

    public LoginPanel(MainFrame mainFrame, Authorise authService) {
        this.mainFrame = mainFrame;
        this.authService = authService;

        setLayout(new GridBagLayout());

        // Centered Card Panel for Login Form
        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Administrator Login"),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Employee Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formCard.add(titleLabel, gbc);

        // Username Row
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        formCard.add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(18);
        gbc.gridx = 1;
        formCard.add(usernameField, gbc);

        // Password Row
        gbc.gridy = 2;
        gbc.gridx = 0;
        formCard.add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(18);
        gbc.gridx = 1;
        formCard.add(passwordField, gbc);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        loginButton = new JButton("Login");
        exitButton = new JButton("Exit");
        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 8, 4, 8);
        formCard.add(buttonPanel, gbc);

        add(formCard);

       
        loginButton.addActionListener(e -> handleLogin());
        passwordField.addActionListener(e -> handleLogin()); 
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try {
            boolean success = authService.login(username, password);
            if (success) {
                mainFrame.showDashboard();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
                passwordField.setText("");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
}