
package EmsManger;
import Employee.Employee;
import Department.Department;
import java.util.*;
import java.io.*;

public class FileHandler {
    private static final String DATA_FOLDER = "data";
    private static final String EMPLOYEES_FILE = DATA_FOLDER + File.separator + "employees.ser";
    private static final String DEPARTMENTS_FILE = DATA_FOLDER + File.separator + "departments.ser";
    
    public FileHandler() {
        ensureDataFolderExists();
    }

    private void ensureDataFolderExists() {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }
    }
    
    // Save & Load Employees -----------------------------------------
    
    public void saveEmployees(List<Employee> employees) {
        ensureDataFolderExists();
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(EMPLOYEES_FILE))) {
            out.writeObject(new ArrayList<>(employees));
        } catch (IOException e) {
            throw new IllegalStateException("Error saving employee data to file.", e);
        }
    }
    
    
    public List<Employee> loadEmployees() {
        File file = new File(EMPLOYEES_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object data = in.readObject();
            if (data instanceof List<?>) {
                return (List<Employee>) data;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Could not load employees file. Starting with empty list.");
        }
        return new ArrayList<>();
    }
    
     // Save & Load Departments -----------------------------------------
    
    public void saveDepartments(List<Department> departments) {
        ensureDataFolderExists();
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DEPARTMENTS_FILE))) {
            out.writeObject(new ArrayList<>(departments));
        } catch (IOException e) {
            throw new IllegalStateException("Error saving department data to file.", e);
        }
    }
    
    public List<Department> loadDepartments() {
        File file = new File(DEPARTMENTS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object data = in.readObject();
            if (data instanceof List<?>) {
                return (List<Department>) data;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Could not load departments file. Starting with empty list.");
        }
        return new ArrayList<>();
    }
   
}
