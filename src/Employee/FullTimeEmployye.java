
package Employee;
 
public class FullTimeEmployye extends Employee {
    private static final long serialVersionUID = 1L;
    
    private double basicSalary;
    private double bonus;

    public FullTimeEmployye(double basicSalary, double bonus, String id, String fullname, String department, int age, String position, EmployeeType employeeType) {
        super(id, fullname, department, age, position, employeeType.FULL_TIME);
        this.basicSalary = validateBasicSalary(basicSalary);
        this.bonus = validateBonus(bonus);
    }
    
    // validate helpers-----------------------------------
    
    private double validateBasicSalary(double basicSalary){
        if (basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }
        return basicSalary;
    }
    
    private double validateBonus(double bonus){
        if (bonus < 0) {
            throw new IllegalArgumentException("bonus cannot be negative.");
        }
        return bonus;
    }
    
    //setters------------------------------

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = validateBasicSalary(basicSalary);
    }

    public void setBonus(double bonus) {
        this.bonus = validateBonus(bonus);
    }
    
    //getters--------------------------------

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getBonus() {
        return bonus;
    }
    
    // methods--------------------------------
    
    @Override
    public double calculateMonthlySalary() {
        return basicSalary + bonus;
    }
    
}
