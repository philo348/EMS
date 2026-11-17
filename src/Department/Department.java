package Department;

import java.io.Serializable;

public class Department implements Serializable {
    private static final long serialVersionUID = 1L;

    private String departmentId;
    private String name;
    private DepartmentType departmentType;

    public Department(String departmentId, String name, DepartmentType departmentType) {
        this.departmentId = validateId(departmentId);
        this.name = validateName(name);
        this.departmentType = validateType(departmentType);
    }

    // Setters-----------------------------------
    public void setDepartmentId(String departmentId) { this.departmentId = validateId(departmentId); }
    public void setName(String name) { this.name = validateName(name); }
    public void setDepartmentType(DepartmentType departmentType) { this.departmentType = validateType(departmentType); }

    // Validation Helpers-------------------------
    private String validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Department ID is required.");
        }
        return id.trim();
    }

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        return name.trim();
    }

    private DepartmentType validateType(DepartmentType type) {
        if (type == null) {
            throw new IllegalArgumentException("Department type is required.");
        }
        return type;
    }

    // Getters-------------------------------------
    public String getDepartmentId() { return departmentId; }
    public String getName() { return name; }
    public DepartmentType getDepartmentType() { return departmentType; }

    //methodes-------------------------------------
    
    @Override
    public String toString() {
        return name + " (" + departmentType + ")";
    }
}