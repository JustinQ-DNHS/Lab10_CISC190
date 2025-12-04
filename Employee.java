
/**
 * Employee class to represent employees
 *
 * @author Justin Quach
 * @version v1.0
 * @since 12/3/2025
 */
public class Employee extends Person
{
    private int hireYear;
    private String idNum;
    /**
     * Default constructor for Employee class
     */
    public Employee() {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }
    /**
     * Constructor for Employee class
     * @param name Name of Employee
     * @param hireYear Year employee was hired
     * @param idNum ID number of employee class
     */
    public Employee(String name, int hireYear, String idNum) {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }
    /**
     * Gets the total years an employee has been working
     * @return Years the employee has been working with company
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }
    /**
     * Sets the hire year for an employee
     * @param hireYear New hire year for employee
     */
    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }
    /**
     * Gets the hire year for an employee
     * @return The hire year of the employee
     */
    public int getHireYear() {
        return hireYear;
    }
    /**
     * Sets the ID number of the employee
     * @param idNum New ID number of the employee
     */
    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }
    /**
     * Gets the ID number of the employee
     * @return ID number of the employee
     */
    public String getIdNum() {
        return idNum;
    }
    /**
     * Overrides default equals class method
     * Checks if employee ID number matches input
     * @param o Object to compare ID number to
     * @return Comparison of ID number, if equal true, if not equal false
     */
    @Override
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass()==o.getClass()) {
            Employee copy = (Employee)o;
            if (idNum.equalsIgnoreCase(copy.idNum)) {
                isEqual = true;
            }
        }
        return isEqual;
    }
    /**
     * Overrides Person toString class method
     * Converts class to a string representation
     * @return String showing name, id number, year hired, years of service
     */
    @Override
    public String toString() {
        return String.format("%s\nID Number: %s\nYear Hired: %s, Years of Service: %s",
                                super.toString(), idNum, hireYear,
                                getServiceYears()
                            );
    }
}