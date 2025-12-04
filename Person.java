
/**
 * Person class to represent a person
 *
 * @author Justin Quach
 * @version v1.0
 * @since 12/3/2025
 */
public class Person
{
    private String name;
    public final static int CURRENT_YEAR = 2025;
    /**
     * Default constructor for Person class
     */
    public Person() {
        name = "No name yet";
    }
    /**
     * Constructor for Person class
     * @param name Name of Person instance
     */
    public Person(String name) {
        this.name = name;
    }
    /**
     * Sets a new name for the Person class
     * @param name New name for Person class
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Gets the name for the Person class
     * @return Name of the Person class instance
     */
    public String getName() {
        return name;
    }
    /**
     * Override toString of class to instead show "Name: <name of person>"
     * @return Name: <name var>
     */
    @Override
    public String toString() {
        return "Name: " + name;
    }
}