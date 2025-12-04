
/**
 * FullTime class to represent full time employees
 *
 * @author Justin Quach
 * @version v1.0
 * @since 12/3/2025
 */
public class FullTime extends Employee
{
    private double salary;
    /**
     * Default constructor for FullTime
     */
    public FullTime() {
        super();
        salary = 0.0;
    }
    /**
     * Constructor for FullTime
     * @param name Name of employee
     * @param hireYear Year employee was hired
     * @param idNum ID number of employee
     * @param salary Salary of employee
     */
    public FullTime(String name, int hireYear, String idNum, double salary) {
        super(name, hireYear, idNum);
        this.salary = salary;
    }
    /**
     * Gets the salary of employee
     * @return Salary of employee
     */
    public double getSalary() {
        return salary;
    }
    /**
     * Sets the salary of the employee
     * @param salary New salary of employee
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }
    /**
     * Overrides the toString method of Employee
     * Creates a string representation of the employee class information
     * @return Name, ID Number, Year Hired, Years of Service, Salary
     */
    @Override
    public String toString() {
        return String.format("%s\nSalary: $%,.2f", super.toString(), salary);
    }
}