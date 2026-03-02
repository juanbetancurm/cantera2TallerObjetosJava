/**
 * Represents the principal of an academic institution.
 * This class is not designed for subclassing.
 * @author Juan Betancur
 */
public class Principal {

    /**
     * Official name of the institution the principal manages.
     */
    public String schoolName;

    /**
     * Unique identifier assigned to the principal by the education authority.
     */
    private String principalId;

    /**
     * Private administrative access code used for system-level operations.
     */
    private String adminCode;

    /**
     * Total annual budget assigned to the institution in Colombian pesos.
     */
    private double annualBudget;

    /**
     * Number of consecutive years the principal has held this position.
     */
    protected int yearsOfService;

    /**
     * Total number of active staff members currently employed at the institution.
     */
    protected int staffCount;

    /**
     * Creates an instance of the Principal class.
     * @param schoolName   Official name of the institution.
     * @param principalId  Unique identifier for this principal.
     * @param adminCode    Administrative access code.
     * @param annualBudget Annual budget assigned to the institution in Colombian pesos.
     */
    public Principal(String schoolName, String principalId,
                     String adminCode, double annualBudget) {
        this.schoolName    = schoolName;
        this.principalId   = principalId;
        this.adminCode     = adminCode;
        this.annualBudget  = annualBudget;
        this.yearsOfService = 0;
        this.staffCount    = 0;
    }

    /**
     * Returns the unique identifier of the principal.
     * @return Principal ID string.
     */
    public String getPrincipalId() {
        return principalId;
    }

    /**
     * Returns the official name of the institution.
     * @return School name string.
     */
    public String getSchoolName() {
        return schoolName;
    }

    /**
     * Returns the remaining annual budget of the institution.
     * @return Remaining budget in Colombian pesos.
     */
    public double getAnnualBudget() {
        return annualBudget;
    }

    /**
     * Sets the administrative access code of the principal.
     * @param adminCode New administrative code to assign.
     */
    public void setAdminCode(String adminCode) {
        this.adminCode = adminCode;
    }

    /**
     * Returns the number of years the principal has held this position.
     * @return Years of service.
     */
    public int getYearsOfService() {
        return yearsOfService;
    }

    /**
     * Sets the number of years the principal has held this position.
     * @param yearsOfService New years of service value. Must be zero or greater.
     * @throws IllegalArgumentException if the value is negative.
     */
    public void setYearsOfService(int yearsOfService) {
        if (yearsOfService < 0) {
            throw new IllegalArgumentException("Years of service cannot be negative");
        }
        this.yearsOfService = yearsOfService;
    }

    /**
     * Returns the total number of active staff members at the institution.
     * @return Staff count.
     */
    public int getStaffCount() {
        return staffCount;
    }

    /**
     * Sets the total number of active staff members at the institution.
     * @param staffCount New staff count. Must be zero or greater.
     * @throws IllegalArgumentException if the value is negative.
     */
    public void setStaffCount(int staffCount) {
        if (staffCount < 0) {
            throw new IllegalArgumentException("Staff count cannot be negative");
        }
        this.staffCount = staffCount;
    }

    /**
     * Verifies whether the provided code matches the stored administrative access code.
     * @param code Access code to validate.
     * @return true if the code matches, false otherwise.
     */
    private boolean validateAdminCode(String code) {
        return this.adminCode.equals(code);
    }

    /**
     * Returns a formatted summary of the principal's institutional information.
     * @return Formatted string with ID, name, school, service years, staff, and budget.
     */
    public String getInstitutionSummary() {
        return String.format(
            "ID: %s | Name: %s | School: %s | Service: %d years | Staff: %d | Budget: $%.2f",
            principalId, schoolName, schoolName, yearsOfService, staffCount, annualBudget
        );
    }
}