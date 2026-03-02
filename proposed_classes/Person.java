import java.util.Date;

/**
 * Represents a person with basic identification and physical attributes.
 * @author Juan Betancur
 */
public class Person {

    /**
     * First name of the person.
     */
    public String name;

    /**
     * First last name of the person.
     */
    public String lastName1;

    /**
     * Second last name of the person.
     */
    public String lastName2;

    /**
     * Date of birth of the person using java.util.Date.
     */
    public Date dateBirth;

    /**
     * Height of the person in meters.
     */
    public float height;

    /**
     * This constructor creates an instance of the Person class.
     * @param name      First name of the person.
     * @param lastName1 First last name of the person.
     * @param lastName2 Second last name of the person.
     * @param dateBirth Date of birth of the person.
     * @param height    Height of the person in meters.
     */
    public Person(String name, String lastName1, String lastName2, Date dateBirth, float height) {
        this.name      = name;
        this.lastName1 = lastName1;
        this.lastName2 = lastName2;
        this.dateBirth = dateBirth;
        this.height    = height;
    }

    /**
     * Sets the first name of the person.
     * @param name New first name to assign.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the first name of the person.
     * @return First name of the person.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the complete full name combining first name and both last names.
     * @return Full name as a single formatted string.
     */
    public String getFullName() {
        return name + " " + lastName1 + " " + lastName2;
    }

    /**
     * Returns the date of birth of the person.
     * @return Date of birth.
     */
    public Date getDateBirth() {
        return dateBirth;
    }

    /**
     * Sets the date of birth of the person.
     * @param dateBirth New date of birth to assign.
     */
    public void setDateBirth(Date dateBirth) {
        this.dateBirth = dateBirth;
    }

    /**
     * Returns the height of the person in meters.
     * @return Height in meters.
     */
    public float getHeight() {
        return height;
    }

    /**
     * Sets the height of the person.
     * @param height New height in meters.
     */
    public void setHeight(float height) {
        this.height = height;
    }
}