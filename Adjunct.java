
/**
 * Adjunct class to represent adjuncts
 *
 * @author Justin Quach
 * @version v1.0
 * @since 12/3/2025
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;
    /**
     * Default constructor
     */
    public Adjunct() {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }
    /**
     * Constructor for Adjunct
     * @param name Name of hire
     * @param hireYear Year employee was hired
     * @param idNum ID number of hire
     * @param hours Hours hire has worked
     * @param hrRate How much money hire makes an hr
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }
    /**
     * Sets the hours for hire
     * @param hours New hours of hire
     */
    public void setHours(double hours) {this.hours = hours;}
    /**
     * Gets the hours for hire
     * @return Number of hours hire has worked
     */
    public double getHours() {return hours;}
    /**
     * Sets the hrRate for hire
     * @param hrRate Amount of money hire will make an hour
     */
    public void setHrRate(double hrRate) {this.hrRate = hrRate;}
    /**
     * Gets the hrRate for hire
     * @return Amount of money hire makes an hour
     */
    public double getHrRate() {return hrRate;}
    /**
     * Gets the salary of hire
     * @return How much money hire should make depending on num of hours worked and hourly 
     * rate
     */
    public double getSalary() {return hrRate * hours;}
    /**
     * Overrides the Employee toString method
     * Creates a string representation of adjuncts information
     * @return Shows name, id number, year hired, years of service, hours, hourly rate, 
     * salary with cash values rounded to decimal values and dollar signs
     */
    @Override
    public String toString() {
        return String.format("%s\nHours: %,.2f, Hourly Rate: $%,.2f, Salary: $%,.2f",
                            super.toString(), hours, hrRate, getSalary()
        );
    }
}