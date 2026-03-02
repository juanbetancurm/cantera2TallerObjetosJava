/**
 * Represents a bank account with an account number and an activation status.
 * @author Juan Betancur
 */
public class BankAccount {

    /**
     * Unique numeric identifier for the bank account.
     */
    private int accountNumber;

    /**
     * Indicates whether the bank account is currently activated.
     */
    protected boolean activated;

    /**
     * Creates an instance of the BankAccount class.
     * @param accountNumber Unique numeric identifier to assign to this account.
     */
    public BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.activated     = false;
    }

    /**
     * Sets the activation status of the bank account.
     * @param activated New activation status: true to activate, false to deactivate.
     */
    public void setActived(boolean activated) {
        this.activated = activated;
    }

    /**
     * Returns the current activation status of the bank account.
     * @return true if the account is activated, false otherwise.
     */
    public boolean getActived() {
        return activated;
    }

    /**
     * Returns the account number of this bank account.
     * @return Unique account number.
     */
    public int getAccountNumber() {
        return accountNumber;
    }
}