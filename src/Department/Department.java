package Department;

import java.io.Serializable;

public class Department implements Serializable {
    private static final long serialVersionUID = 1L;

    private String departmentId;
    private String name;
    

    public Department(String departmentId, String name) {
        this.departmentId = validateId(departmentId);
        this.name = validateName(name);
        
    }

    // Setters-----------------------------------
    public void setDepartmentId(String departmentId) { this.departmentId = validateId(departmentId); }
    public void setName(String name) { this.name = validateName(name); }
   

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



    // Getters-------------------------------------
    public String getDepartmentId() { return departmentId; }
    public String getName() { return name; }
   

    //methodes-------------------------------------
    
    @Override
    public String toString() {
        return name + " (" + name + ")";
    }
}