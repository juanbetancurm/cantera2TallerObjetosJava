/**
 * Represents a student enrolled in an academic institution.
 * @author Juan Betancur
 */
public class Student {

    /**
     * Unique institutional identifier assigned to the student.
     */
    private String studentId;

    /**
     * Full name of the student.
     */
    public String fullName;

    /**
     * Current grade average of the student, on a scale from 0.0 to 5.0.
     */
    private double gradeAverage;

    /**
     * Number of unjustified absences accumulated in the current academic period.
     */
    private int absenceCount;

    /**
     * Year in which the student was first enrolled at the institution.
     */
    protected int enrollmentYear;

    /**
     * Name of the academic program the student belongs to.
     */
    protected String programName;

    /**
     * Creates an instance of the Student class.
     * @param studentId      Unique institutional identifier for the student.
     * @param fullName       Full name of the student.
     * @param enrollmentYear Year in which the student enrolled.
     * @param programName    Name of the academic program.
     */
    public Student(String studentId, String fullName, int enrollmentYear, String programName) {
        this.studentId      = studentId;
        this.fullName       = fullName;
        this.enrollmentYear = enrollmentYear;
        this.programName    = programName;
        this.gradeAverage   = 0.0;
        this.absenceCount   = 0;
    }

    /**
     * Returns the unique institutional identifier of the student.
     * @return Student ID string.
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the current grade average of the student.
     * @return Grade average on a scale from 0.0 to 5.0.
     */
    public double getGradeAverage() {
        return gradeAverage;
    }

    /**
     * Sets the grade average of the student.
     * @param gradeAverage New grade average on a scale from 0.0 to 5.0.
     * @throws IllegalArgumentException if the value is outside the 0.0–5.0 range.
     */
    public void setGradeAverage(double gradeAverage) {
        if (gradeAverage < 0.0 || gradeAverage > 5.0) {
            throw new IllegalArgumentException("Grade average must be between 0.0 and 5.0");
        }
        this.gradeAverage = gradeAverage;
    }

    /**
     * Returns the number of unjustified absences of the student.
     * @return Absence count.
     */
    public int getAbsenceCount() {
        return absenceCount;
    }

    /**
     * Sets the number of unjustified absences of the student.
     * @param absenceCount New absence count. Must be zero or greater.
     * @throws IllegalArgumentException if the value is negative.
     */
    public void setAbsenceCount(int absenceCount) {
        if (absenceCount < 0) {
            throw new IllegalArgumentException("Absence count cannot be negative");
        }
        this.absenceCount = absenceCount;
    }

    /**
     * Returns the enrollment year of the student.
     * @return Enrollment year.
     */
    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    /**
     * Returns the name of the academic program the student belongs to.
     * @return Program name string.
     */
    public String getProgramName() {
        return programName;
    }

    /**
     * Returns a formatted summary of the student's academic information.
     * @return Formatted string with ID, name, program, enrollment year, average, and absences.
     */
    public String getAcademicSummary() {
        return String.format(
            "ID: %s | Name: %s | Program: %s | Enrolled: %d | Average: %.2f | Absences: %d",
            studentId, fullName, programName, enrollmentYear, gradeAverage, absenceCount
        );
    }
}