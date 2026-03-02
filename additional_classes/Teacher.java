import java.util.ArrayList;

/**
 * Represents a teacher employed at an academic institution.
 * This class is not designed for subclassing.
 * @author Juan Betancur
 */
public class Teacher {

    /**
     * Unique employee identifier assigned to the teacher by the institution.
     */
    private String employeeId;

    /**
     * Full name of the teacher.
     */
    public String fullName;

    /**
     * Monthly salary of the teacher in Colombian pesos.
     */
    private double salary;

    /**
     * Total number of years the teacher has been working in education.
     */
    private int yearsOfExperience;

    /**
     * Name of the academic department the teacher currently belongs to.
     */
    protected String department;

    /**
     * List of subject names currently assigned to this teacher, using java.util.ArrayList.
     */
    protected ArrayList<String> assignedSubjects;

    /**
     * Creates an instance of the Teacher class.
     * @param employeeId        Unique employee identifier.
     * @param fullName          Full name of the teacher.
     * @param salary            Monthly salary in Colombian pesos.
     * @param yearsOfExperience Total years of professional teaching experience.
     * @param department        Name of the department this teacher belongs to.
     */
    public Teacher(String employeeId, String fullName, double salary,
                   int yearsOfExperience, String department) {
        this.employeeId        = employeeId;
        this.fullName          = fullName;
        this.salary            = salary;
        this.yearsOfExperience = yearsOfExperience;
        this.department        = department;
        this.assignedSubjects  = new ArrayList<>();
    }

    /**
     * Returns the unique employee identifier of the teacher.
     * @return Employee ID string.
     */
    public String getEmployeeId() {
        return employeeId;
    }

    /**
     * Returns the monthly salary of the teacher.
     * @return Salary in Colombian pesos.
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets the monthly salary of the teacher.
     * @param salary New salary in Colombian pesos. Must be greater than zero.
     * @throws IllegalArgumentException if the salary is zero or negative.
     */
    public void setSalary(double salary) {
        if (salary <= 0) {
            throw new IllegalArgumentException("Salary must be greater than zero");
        }
        this.salary = salary;
    }

    /**
     * Returns the years of professional teaching experience.
     * @return Years of experience.
     */
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    /**
     * Returns the name of the department the teacher belongs to.
     * @return Department name string.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department the teacher belongs to.
     * @param department New department name.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Adds a subject to the list of subjects assigned to this teacher.
     * @param subjectName Name of the subject to assign.
     */
    public void assignSubject(String subjectName) {
        this.assignedSubjects.add(subjectName);
    }

    /**
     * Returns the list of subjects currently assigned to this teacher.
     * @return ArrayList of subject name strings.
     */
    public ArrayList<String> getAssignedSubjects() {
        return assignedSubjects;
    }

    /**
     * Returns a formatted summary of the teacher's employment information.
     * @return Formatted string with ID, name, department, experience, and salary.
     */
    public String getEmploymentSummary() {
        return String.format(
            "ID: %s | Name: %s | Department: %s | Experience: %d years | Salary: $%.2f",
            employeeId, fullName, department, yearsOfExperience, salary
        );
    }
}