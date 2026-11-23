package gui;

import Department.Department;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import EmsManger.EmsManager;

public class DepartmentPanel extends JPanel {
    private final DashboardPanel dashboardPanel;
    private final EmsManager emsManager;

    private final JTextField idField;
    private final JTextField nameField;
    private final DefaultTableModel tableModel;
    private final JTable departmentTable;

    public DepartmentPanel(DashboardPanel dashboardPanel, EmsManager emsManager) {
        this.dashboardPanel = dashboardPanel;
        this.emsManager = emsManager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top Form: Add New Department (Lab Section 4.3)
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Department"));

        addPanel.add(new JLabel("Department ID:"));
        idField = new JTextField(10);
        addPanel.add(idField);

        addPanel.add(new JLabel("Department Name:"));
        nameField = new JTextField(18);
        addPanel.add(nameField);

        JButton addButton = new JButton("Add Department");
        addPanel.add(addButton);

        add(addPanel, BorderLayout.NORTH);

        // Center Table: View Departments
        String[] columns = {"Department ID", "Department Name"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Prevent inline cell editing
            }
        };

        departmentTable = new JTable(tableModel);
        departmentTable.setRowHeight(24);
        add(new JScrollPane(departmentTable), BorderLayout.CENTER);
        
        //buttuns
        
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        JButton deleteButton = new JButton("Delete Selected");
        actionButtons.add(deleteButton);
        bottomPanel.add(actionButtons, BorderLayout.WEST);
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Event Listener
        addButton.addActionListener(e -> handleAddDepartment());
        deleteButton.addActionListener(e -> handleDeleteSelected());

        
    }

    private void handleAddDepartment() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Both Department ID and Department Name are required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            Department department = new Department(id, name);
            emsManager.addDepartment(department);

            idField.setText("");
            nameField.setText("");

            // Refresh tables AND update department dropdowns across the other tabs
            dashboardPanel.refreshAllData();

            JOptionPane.showMessageDialog(
                    this,
                    "Department added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IllegalStateException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error Adding Department",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void handleDeleteSelected(){
        Department selected = getSelectedDepartment();
        if (selected == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a department from the table to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete department '" + selected.getName() + "' (ID: " + selected.getDepartmentId() + ")?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                emsManager.deleteDepartment(selected.getDepartmentId());
                dashboardPanel.refreshAllData();
                JOptionPane.showMessageDialog(
                        this,
                        "Department deleted successfully.",
                        "Deleted",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IllegalStateException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Cannot Delete Department",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private Department getSelectedDepartment(){
        int selectedRow = departmentTable.getSelectedRow();
        if (selectedRow == -1) {
            return null;
        }
        String deptName = tableModel.getValueAt(selectedRow, 1).toString();
        return emsManager.findDepartmentByName(deptName);
    }
        

    public void refreshTable() {
        tableModel.setRowCount(0);
        List<Department> departments = emsManager.getAllDepartments();
        for (Department dept : departments) {
            tableModel.addRow(new Object[]{dept.getDepartmentId(), dept.getName()});
        }
    }
}