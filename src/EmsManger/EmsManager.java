
package EmsManger;
import Employee.Employee;
import Department.*;
import java.util.*;

public class EmsManager {
    private final List<Employee> employees;
    private final List<Department> departments;
    private final FileHandler fileHandler;
    
    public EmsManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
        loadInitialData();
    }
    
    private void loadInitialData() {
        List<Department> savedDepartments = fileHandler.loadDepartments();
        if (savedDepartments != null && !savedDepartments.isEmpty()) {
            departments.addAll(savedDepartments);
        } else {
            seedDefaultDepartments();
        }

        List<Employee> savedEmployees = fileHandler.loadEmployees();
        if (savedEmployees != null) {
            employees.addAll(savedEmployees);
        }
    }
    
    private void seedDefaultDepartments() {
        departments.add(new Department("D1", "IT"));
        departments.add(new Department("D2", "Human Resources"));
        departments.add(new Department("D3", "Finance"));
        departments.add(new Department("D4", "Marketing"));
        departments.add(new Department("D5", "Sales"));
        fileHandler.saveDepartments(departments);
    }
    
    
}
