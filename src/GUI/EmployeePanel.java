package gui;

import Employee.Employee;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import EmsManger.EmsManager;

public class EmployeePanel extends JPanel {
    private final DashboardPanel dashboardPanel;
    private final EmsManager emsManager;

    private final JTextField searchField;
    private final JComboBox<String> departmentFilterCombo;
    private final DefaultTableModel tableModel;
    private final JTable employeeTable;
    private final JLabel totalPayrollLabel;

    public EmployeePanel(DashboardPanel dashboardPanel, EmsManager emsManager) {
        this.dashboardPanel = dashboardPanel;
        this.emsManager = emsManager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top Bar: Search & Department Filter (Lab Section 5.6)
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Search & Filter Employees"));

        filterPanel.add(new JLabel("Search (ID or Name):"));
        searchField = new JTextField(16);
        filterPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        filterPanel.add(searchButton);

        filterPanel.add(new JLabel("Department:"));
        departmentFilterCombo = new JComboBox<>();
        filterPanel.add(departmentFilterCombo);

        JButton resetButton = new JButton("Show All");
        filterPanel.add(resetButton);

        add(filterPanel, BorderLayout.NORTH);

        // Center Table: All Employees + Polymorphic Monthly Salary (Lab Section 5.3)
        String[] columns = {"ID", "Full Name", "Department", "Age", "Position", "Type", "Monthly Salary (EGP)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);
        employeeTable.setRowHeight(24);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(employeeTable), BorderLayout.CENTER);

        // Bottom Bar: Update, Delete, and Total Payroll
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        actionButtons.add(updateButton);
        actionButtons.add(deleteButton);
        bottomPanel.add(actionButtons, BorderLayout.WEST);

        totalPayrollLabel = new JLabel("Total Monthly Payroll: 0.00 EGP");
        totalPayrollLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        bottomPanel.add(totalPayrollLabel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners
        searchButton.addActionListener(e -> handleSearch());
        searchField.addActionListener(e -> handleSearch());
        departmentFilterCombo.addActionListener(e -> handleDepartmentFilter());
        resetButton.addActionListener(e -> {
            searchField.setText("");
            if (departmentFilterCombo.getItemCount() > 0) {
                departmentFilterCombo.setSelectedIndex(0);
            }
            refreshTable();
        });
        updateButton.addActionListener(e -> handleUpdateSelected());
        deleteButton.addActionListener(e -> handleDeleteSelected());

        
    }

    public void refreshDepartmentFilter() {
        departmentFilterCombo.removeAllItems();
        departmentFilterCombo.addItem("All Departments");
        for (String deptName : emsManager.getDepartmentNames()) {
            departmentFilterCombo.addItem(deptName);
        }
    }

    public void refreshTable() {
        populateTable(emsManager.getAllEmployees());
    }

    private void populateTable(List<Employee> list) {
        tableModel.setRowCount(0);
        double totalPayroll = 0;

        for (Employee emp : list) {
            double salary = emp.calculateMonthlySalary(); // Polymorphic call
            totalPayroll += salary;

            tableModel.addRow(new Object[]{
                    emp.getId(),
                    emp.getFullname(),
                    emp.getDepartment(),
                    emp.getAge(),
                    emp.getPosition(),
                    emp.getEmployeeType(),
                    String.format("%.2f", salary)
            });
        }
        totalPayrollLabel.setText(String.format("Total Monthly Payroll: %.2f EGP", totalPayroll));
    }

    private void handleSearch() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            refreshTable();
            return;
        }

        // Check if query is a numeric Employee ID first
        try {
            int searchId = Integer.parseInt(query);
            Employee found = emsManager.searchById(searchId);
            if (found != null) {
                populateTable(List.of(found));
            } else {
                tableModel.setRowCount(0);
                JOptionPane.showMessageDialog(
                        this,
                        "No employee found with ID: " + searchId,
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (NumberFormatException ex) {
            // Otherwise search by name
            List<Employee> matches = emsManager.searchByName(query);
            populateTable(matches);
            if (matches.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No employees found matching: " + query,
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }

    private void handleDepartmentFilter() {
        Object selected = departmentFilterCombo.getSelectedItem();
        if (selected == null) {
            return;
        }
        String dept = selected.toString();
        if ("All Departments".equals(dept)) {
            refreshTable();
        } else {
            List<Employee> filtered = emsManager.filterByDepartment(dept);
            populateTable(filtered);
            if (filtered.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No employees found in department: " + dept,
                        "Filter Result",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }

    private Employee getSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) {
            return null;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        return emsManager.searchById(id);
    }

    private void handleUpdateSelected() {
        Employee selected = getSelectedEmployee();
        if (selected == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee from the table first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        dashboardPanel.openEditEmployeeForm(selected);
    }

    private void handleDeleteSelected() {
        Employee selected = getSelectedEmployee();
        if (selected == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee from the table to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Confirmation 
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete employee '" + selected.getFullname() + "' (ID: " + selected.getId() + ")?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try{
            emsManager.deleteEmployee(selected.getId());
            dashboardPanel.refreshAllData();
            JOptionPane.showMessageDialog(
                    this,
                    "Employee deleted successfully.",
                    "Deleted",
                    JOptionPane.INFORMATION_MESSAGE
            );
            }catch(IllegalArgumentException | IllegalStateException ex){
                        JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Delete Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
            }
        }
    }
}