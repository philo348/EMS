package GUI;

import Employee.Employee;
import Employee.EmployeeType;
import Employee.FullTimeEmployye;
import Employee.PartTimeEmployee;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import EmsManger.EmsManager;

public class EmployeeFormPanel extends JPanel {
    private static final String FULL_TIME_CARD = "FULL_TIME";
    private static final String PART_TIME_CARD = "PART_TIME";

    private final DashboardPanel dashboardPanel;
    private final EmsManager emsManager;

    private final JTextField idField;
    private final JTextField fullNameField;
    private final JComboBox<String> departmentCombo;
    private final JTextField ageField;
    private final JTextField positionField;
    private final JComboBox<EmployeeType> typeCombo;

    // Dynamic Salary Cards (Lab Section 5.2)
    private final CardLayout salaryCardLayout;
    private final JPanel salaryFieldsPanel;
    private final JTextField basicSalaryField;
    private final JTextField bonusField;
    private final JTextField hourlyRateField;
    private final JTextField hoursWorkedField;

    private final JButton saveButton;
    private final JButton clearButton;

    // Tracks whether we are adding a new employee (null) or updating an existing one
    private Integer editingEmployeeId = null;

    public EmployeeFormPanel(DashboardPanel dashboardPanel, EmsManager emsManager) {
        this.dashboardPanel = dashboardPanel;
        this.emsManager = emsManager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JPanel formContainer = new JPanel(new GridBagLayout());
        formContainer.setBorder(BorderFactory.createTitledBorder("Employee Information"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Employee ID
        gbc.gridx = 0; gbc.gridy = 0;
        formContainer.add(new JLabel("Employee ID (Integer):"), gbc);
        idField = new JTextField(18);
        gbc.gridx = 1;
        formContainer.add(idField, gbc);

        // Row 1: Full Name
        gbc.gridx = 0; gbc.gridy = 1;
        formContainer.add(new JLabel("Full Name:"), gbc);
        fullNameField = new JTextField(18);
        gbc.gridx = 1;
        formContainer.add(fullNameField, gbc);

        // Row 2: Department Dropdown (Lab Section 4.3)
        gbc.gridx = 0; gbc.gridy = 2;
        formContainer.add(new JLabel("Department:"), gbc);
        departmentCombo = new JComboBox<>();
        gbc.gridx = 1;
        formContainer.add(departmentCombo, gbc);

        // Row 3: Age
        gbc.gridx = 0; gbc.gridy = 3;
        formContainer.add(new JLabel("Age:"), gbc);
        ageField = new JTextField(18);
        gbc.gridx = 1;
        formContainer.add(ageField, gbc);

        // Row 4: Position
        gbc.gridx = 0; gbc.gridy = 4;
        formContainer.add(new JLabel("Position:"), gbc);
        positionField = new JTextField(18);
        gbc.gridx = 1;
        formContainer.add(positionField, gbc);

        // Row 5: Employee Type Dropdown (Lab Section 5.2)
        gbc.gridx = 0; gbc.gridy = 5;
        formContainer.add(new JLabel("Employee Type:"), gbc);
        typeCombo = new JComboBox<>(EmployeeType.values());
        gbc.gridx = 1;
        formContainer.add(typeCombo, gbc);

        // Row 6: Dynamic Salary Fields Panel
        salaryCardLayout = new CardLayout();
        salaryFieldsPanel = new JPanel(salaryCardLayout);
        salaryFieldsPanel.setBorder(BorderFactory.createTitledBorder("Salary Details"));

        // Full-Time Card
        JPanel fullTimeCard = new JPanel(new GridBagLayout());
        GridBagConstraints ftGbc = new GridBagConstraints();
        ftGbc.insets = new Insets(5, 8, 5, 8);
        ftGbc.fill = GridBagConstraints.HORIZONTAL;

        ftGbc.gridx = 0; ftGbc.gridy = 0;
        fullTimeCard.add(new JLabel("Basic Monthly Salary (EGP):"), ftGbc);
        basicSalaryField = new JTextField(14);
        ftGbc.gridx = 1;
        fullTimeCard.add(basicSalaryField, ftGbc);

        ftGbc.gridx = 0; ftGbc.gridy = 1;
        fullTimeCard.add(new JLabel("Monthly Bonus (EGP):"), ftGbc);
        bonusField = new JTextField(14);
        ftGbc.gridx = 1;
        fullTimeCard.add(bonusField, ftGbc);

        // Part-Time Card
        JPanel partTimeCard = new JPanel(new GridBagLayout());
        GridBagConstraints ptGbc = new GridBagConstraints();
        ptGbc.insets = new Insets(5, 8, 5, 8);
        ptGbc.fill = GridBagConstraints.HORIZONTAL;

        ptGbc.gridx = 0; ptGbc.gridy = 0;
        partTimeCard.add(new JLabel("Hourly Rate (EGP):"), ptGbc);
        hourlyRateField = new JTextField(14);
        ptGbc.gridx = 1;
        partTimeCard.add(hourlyRateField, ptGbc);

        ptGbc.gridx = 0; ptGbc.gridy = 1;
        partTimeCard.add(new JLabel("Hours Worked / Month:"), ptGbc);
        hoursWorkedField = new JTextField(14);
        ptGbc.gridx = 1;
        partTimeCard.add(hoursWorkedField, ptGbc);

        salaryFieldsPanel.add(fullTimeCard, FULL_TIME_CARD);
        salaryFieldsPanel.add(partTimeCard, PART_TIME_CARD);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        formContainer.add(salaryFieldsPanel, gbc);

        // Buttons Row
        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        saveButton = new JButton("Add Employee");
        clearButton = new JButton("Clear / Reset Form");
        buttonBar.add(saveButton);
        buttonBar.add(clearButton);

        gbc.gridy = 7;
        formContainer.add(buttonBar, gbc);

        add(formContainer, BorderLayout.NORTH);

        // Event Listeners (Lab Section 5.2 & 6.3)
        typeCombo.addActionListener(e -> updateVisibleSalaryFields());
        saveButton.addActionListener(e -> handleSaveEmployee());
        clearButton.addActionListener(e -> resetForm());

        
        updateVisibleSalaryFields();
    }

    public void refreshDepartments() {
        Object current = departmentCombo.getSelectedItem();
        departmentCombo.removeAllItems();
        for (String name : emsManager.getDepartmentNames()) {
            departmentCombo.addItem(name);
        }
        if (current != null) {
            departmentCombo.setSelectedItem(current);
        }
    }

    private void updateVisibleSalaryFields() {
        EmployeeType selectedType = (EmployeeType) typeCombo.getSelectedItem();
        if (selectedType == EmployeeType.PART_TIME) {
            salaryCardLayout.show(salaryFieldsPanel, PART_TIME_CARD);
        } else {
            salaryCardLayout.show(salaryFieldsPanel, FULL_TIME_CARD);
        }
    }

    public void loadEmployeeForEdit(Employee emp) {
        refreshDepartments();
        editingEmployeeId = emp.getId();

        idField.setText(String.valueOf(emp.getId()));
        fullNameField.setText(emp.getFullname());
        departmentCombo.setSelectedItem(emp.getDepartment());
        ageField.setText(String.valueOf(emp.getAge()));
        positionField.setText(emp.getPosition());
        typeCombo.setSelectedItem(emp.getEmployeeType());
        updateVisibleSalaryFields();

        if (emp instanceof FullTimeEmployye ft) {
            basicSalaryField.setText(String.valueOf(ft.getBasicSalary()));
            bonusField.setText(String.valueOf(ft.getBonus()));
            hourlyRateField.setText("");
            hoursWorkedField.setText("");
        } else if (emp instanceof PartTimeEmployee pt) {
            hourlyRateField.setText(String.valueOf(pt.getHourlyRate()));
            hoursWorkedField.setText(String.valueOf(pt.getHoursWorked()));
            basicSalaryField.setText("");
            bonusField.setText("");
        }

        saveButton.setText("Save Changes");
    }

    public void resetForm() {
        editingEmployeeId = null;
        idField.setText("");
        fullNameField.setText("");
        ageField.setText("");
        positionField.setText("");
        basicSalaryField.setText("");
        bonusField.setText("");
        hourlyRateField.setText("");
        hoursWorkedField.setText("");
        if (departmentCombo.getItemCount() > 0) {
            departmentCombo.setSelectedIndex(0);
        }
        typeCombo.setSelectedIndex(0);
        updateVisibleSalaryFields();
        saveButton.setText("Add Employee");
    }

    private void handleSaveEmployee() {
        try {
            // 1. Check required common text fields
            String idText = idField.getText().trim();
            String fullName = fullNameField.getText().trim();
            String ageText = ageField.getText().trim();
            String position = positionField.getText().trim();
            Object selectedDept = departmentCombo.getSelectedItem();
            EmployeeType selectedType = (EmployeeType) typeCombo.getSelectedItem();

            if (idText.isEmpty() || fullName.isEmpty() || ageText.isEmpty() || position.isEmpty() || selectedDept == null || selectedType == null) {
                throw new IllegalArgumentException("All required fields must be completed.");
            }
            if (!fullName.matches("[a-zA-Z\\s]+")){
                throw new IllegalArgumentException("Name must be all characters");
            }

            // 2. Parse numeric ID and Age (Lab Section 8 Rules 2 & 3)
            int id;
            int age;
            try {
                id = Integer.parseInt(idText);
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Employee ID and Age must be valid integers.");
            }

            // 3. Build appropriate polymorphic subclass based on EmployeeType (Lab Section 5.2)
            Employee employee;
            if (selectedType == EmployeeType.FULL_TIME) {
                String basicText = basicSalaryField.getText().trim();
                String bonusText = bonusField.getText().trim();
                if (basicText.isEmpty() || bonusText.isEmpty()) {
                    throw new IllegalArgumentException("Basic salary and bonus are required for Full-Time employees.");
                }
                double basicSalary;
                double bonus;
                try {
                    basicSalary = Double.parseDouble(basicText);
                    bonus = Double.parseDouble(bonusText);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Basic salary and bonus must be valid numbers.");
                }
                employee = new FullTimeEmployye(basicSalary,bonus,id,fullName, selectedDept.toString(), age, position);
            } else {
                String rateText = hourlyRateField.getText().trim();
                String hoursText = hoursWorkedField.getText().trim();
                if (rateText.isEmpty() || hoursText.isEmpty()) {
                    throw new IllegalArgumentException("Hourly rate and working hours are required for Part-Time employees.");
                }
                double hourlyRate;
                double hoursWorked;
                try {
                    hourlyRate = Double.parseDouble(rateText);
                    hoursWorked = Double.parseDouble(hoursText);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Hourly rate and working hours must be valid numbers.");
                }
                employee = new PartTimeEmployee(hourlyRate,hoursWorked,id, fullName, selectedDept.toString(), age, position);
            }

            // 4. Save via EMSManager (Add vs Update)
            if (editingEmployeeId == null) {
                emsManager.addEmployee(employee);
                JOptionPane.showMessageDialog(
                        this,
                        "Employee added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                emsManager.updateEmployee(editingEmployeeId, employee);
                JOptionPane.showMessageDialog(
                        this,
                        "Employee updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

            resetForm();
            dashboardPanel.switchToEmployeesTab();

        } catch (IllegalStateException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}