
package EmsManger;
import Employee.Employee;
import Department.*;
import java.util.*;

public class EmsManager {
    private final List<Employee> employees;
    private final List<Department> departments;
    private final FileHandler fileHandler;
    private final Authorise authService;
    
    public EmsManager(FileHandler fileHandler,Authorise authService) {
        this.fileHandler = fileHandler;
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
        this.authService = authService;
        loadInitialData();
    }
    
    private void requireLogin() {
    if (!authService.isLoggedIn()) {
        throw new SecurityException("You must be logged in to perform this operation.");
    }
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
    
    public void addDepartment(Department department) {
        requireLogin();
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }

        for (Department existing : departments) {
            if (existing.getDepartmentId().equalsIgnoreCase(department.getDepartmentId())) {
                throw new IllegalArgumentException("Department ID already exists.");
            }
            if (existing.getName().equalsIgnoreCase(department.getName())) {
                throw new IllegalArgumentException("Department name already exists.");
            }
        }

        departments.add(department);
        fileHandler.saveDepartments(departments);
    }
    
    public Department findDepartmentByName(String name) {
        requireLogin();
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        for (Department dept : departments) {
            if (dept.getName().equalsIgnoreCase(name.trim())) {
                return dept;
            }
        }
        return null;
    }
    
    public List<Department> getAllDepartments() {
        return new ArrayList<>(departments);
    }

    public List<String> getDepartmentNames() {
        List<String> names = new ArrayList<>();
        for (Department dept : departments) {
            names.add(dept.getName());
        }
        names.sort(Comparator.naturalOrder());
        return names;
    }
    
    //Employee
    
    public void addEmployee(Employee employee) {
        requireLogin();
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (searchById(employee.getId()) != null) {
            throw new IllegalArgumentException("Employee ID " + employee.getId() + " already exists.");
        }
        if (findDepartmentByName(employee.getDepartment()) == null) {
            throw new IllegalArgumentException("Selected department does not exist.");
        }

        employees.add(employee);
        fileHandler.saveEmployees(employees);
    }
    
    public void updateEmployee(int originalId, Employee updatedEmployee) {
        requireLogin();
        if (updatedEmployee == null) {
            throw new IllegalArgumentException("Updated employee cannot be null.");
        }
        if (findDepartmentByName(updatedEmployee.getDepartment()) == null) {
            throw new IllegalArgumentException("Selected department does not exist.");
        }

        // If the ID was changed, ensure the new ID does not belong to someone else
        if (originalId != updatedEmployee.getId() && searchById(updatedEmployee.getId()) != null) {
            throw new IllegalArgumentException("Employee ID " + updatedEmployee.getId() + " is already in use.");
        }

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == originalId) {
                employees.set(i, updatedEmployee);
                fileHandler.saveEmployees(employees);
                return;
            }
        }
        throw new IllegalArgumentException("Employee with ID " + originalId + " not found.");
    }
    
    public boolean deleteEmployee(int id) {
        requireLogin();
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                employees.remove(i);
                fileHandler.saveEmployees(employees);
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteDepartment(String departmentId){
         requireLogin();
         Department target = null;
         for (Department dept : departments) {
             if (dept.getDepartmentId().equalsIgnoreCase(departmentId.trim())) {
                 target = dept;
                 break;
             }
         }

         if (target == null) {
             return false;
         }

         // Prevent deleting a department if employees are still assigned to it
         for (Employee emp : employees) {
             if (emp.getDepartment().equalsIgnoreCase(target.getName())) {
                 throw new IllegalArgumentException(
                     "Cannot delete department '" + target.getName() + "' because employees are assigned to it."
                 );
             }
         }

         departments.remove(target);
         fileHandler.saveDepartments(departments);
         return true;
     }
    
    
    public List<Employee> getAllEmployees() {
        requireLogin();
        return new ArrayList<>(employees);
    }
    
    public Employee searchById(int id) {
        requireLogin();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
    
    public List<Employee> searchByName(String keyword) {
        requireLogin();
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>(employees);
        }
        String query = keyword.trim().toLowerCase();
        List<Employee> results = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getFullname().toLowerCase().contains(query)) {
                results.add(emp);
            }
        }
        return results;
    }
    
    public List<Employee> filterByDepartment(String departmentName) {
        requireLogin();
        if (departmentName == null || departmentName.trim().isEmpty()) {
            return new ArrayList<>(employees);
        }
        String target = departmentName.trim();
        List<Employee> results = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getDepartment().equalsIgnoreCase(target)) {
                results.add(emp);
            }
        }
        return results;
    }
    
    public double calculateTotalPayroll() {
        requireLogin();
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateMonthlySalary(); // Polymorphic call
        }
        return total;
    }
    
    
    
    
}
