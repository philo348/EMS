
package Employee;

public class PartTimeEmployee extends Employee {
    private static final long serialVersionUID = 1L;
    
    private double hourlyRate;
    private double hoursWorked;

    public PartTimeEmployee(double hourlyRate, double hoursWorked, String id, String fullname, String department, int age, String position, EmployeeType employeeType) {
        super(id, fullname, department, age, position, employeeType);
        this.hourlyRate = validatehourlyRate(hourlyRate);
        this.hoursWorked = validatehoursWorked(hoursWorked);
    }
    
    // validate helpers-------------------------
    
    private double validatehourlyRate(double hourlyRate){
        if ( hourlyRate< 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }
        return hourlyRate;
    }
    
    private double validatehoursWorked(double hoursWorked){
        if (hoursWorked < 0) {
            throw new IllegalArgumentException("bonus cannot be negative.");
        }
        return hoursWorked;
    }
    
    // setters----------------------------------------

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = validatehourlyRate(hourlyRate);
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = validatehoursWorked( hoursWorked);
    }
    
    // getters----------------------------------------

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
    
    // methodes----------------------------------------
    
    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorked;
    }
      
}
