package Employee;
import java.io.Serializable;

public abstract class Employee implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String fullname;
    private String department;
    private int age;
    private String position;
    private EmployeeType employeeType;

    public Employee(String id, String fullname, String department, int age, String position, EmployeeType employeeType) {
        this.id = validateId(id);
        this.fullname = validateFullname(fullname);
        this.department = validateDepartment(department);
        this.age = validateAge(age);
        this.position = validatePosition(position);
        this.employeeType = validateEmployeeType(employeeType);
    }

    // Setters ----------------------------------------
    public void setId(String id) {
        this.id = validateId(id);
    }

    public void setFullname(String fullname) {
        this.fullname = validateFullname(fullname);
    }

    public void setDepartment(String department) {
        this.department = validateDepartment(department);
    }

    public void setAge(int age) {
        this.age = validateAge(age);
    }

    public void setPosition(String position) {
        this.position = validatePosition(position);
    }

    public void setEmployeeType(EmployeeType employeeType) {
        this.employeeType = validateEmployeeType(employeeType);
    }

    // Private Validation -----------------------------------
    private String validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID is required.");
        }
        return id.trim();
    }

    private String validateFullname(String fullname) {
        if (fullname == null || fullname.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name is required.");
        }
        return fullname.trim();
    }

    private String validateDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department is required.");
        }
        return department.trim();
    }

    private int validateAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or older.");
        }
        return age;
    }

    private String validatePosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position is required.");
        }
        return position.trim();
    }

    private EmployeeType validateEmployeeType(EmployeeType employeeType) {
        if (employeeType == null) {
            throw new IllegalArgumentException("Employee type is required.");
        }
        return employeeType;
    }

    // Getters ----------------------------------------
    public String getId() {
        return id;
    }

    public String getFullname() {
        return fullname;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    public EmployeeType getEmployeeType() {
        return employeeType;
    }

    // Methods ----------------------------------------
    public abstract double calculateMonthlySalary();
}