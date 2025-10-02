/**
 * Cheque Payment Implementation
 * Demonstrates POLYMORPHISM - Concrete implementation of abstract Payment class
 */
public class ChequePayment extends Payment {
    private String chequeNumber;
    private String bankName;
    private String branchName;
    private String chequeDate;
    private String accountHolderName;
    private String clearanceStatus; // Pending, Cleared, Bounced
    
    // Clearance Status Constants
    public static final String CLEARANCE_PENDING = "Pending";
    public static final String CLEARANCE_CLEARED = "Cleared";
    public static final String CLEARANCE_BOUNCED = "Bounced";
    
    // Constructors
    public ChequePayment() {
        super();
        this.clearanceStatus = CLEARANCE_PENDING;
    }
    
    public ChequePayment(double amount) {
        super(amount);
        this.clearanceStatus = CLEARANCE_PENDING;
    }
    
    public ChequePayment(double amount, String chequeNumber, String bankName, 
                        String branchName, String chequeDate, String accountHolderName) {
        super(amount);
        this.chequeNumber = chequeNumber;
        this.bankName = bankName;
        this.branchName = branchName;
        this.chequeDate = chequeDate;
        this.accountHolderName = accountHolderName;
        this.clearanceStatus = CLEARANCE_PENDING;
    }
    
    /**
     * Process cheque payment - validates cheque details and submits for clearance
     * Overrides abstract method from Payment class
     */
    @Override
    public String processPayment() {
        if (!validate()) {
            this.status = STATUS_FAILED;
            return "Payment failed: Invalid cheque details";
        }
        
        // Cheque is submitted for clearance, not immediately successful
        this.status = STATUS_PENDING;
        this.clearanceStatus = CLEARANCE_PENDING;
        
        return "Cheque payment submitted for clearance." +
               "\nTransaction ID: " + transactionId +
               "\nCheque Number: " + chequeNumber +
               "\nBank: " + bankName + ", " + branchName +
               "\nCheque Date: " + chequeDate +
               "\nAccount Holder: " + accountHolderName +
               "\nAmount: ₹" + amount +
               "\nStatus: Pending Clearance (3-5 business days)";
    }
    
    /**
     * Update clearance status after bank processing
     */
    public void updateClearanceStatus(String status) {
        this.clearanceStatus = status;
        if (CLEARANCE_CLEARED.equals(status)) {
            this.status = STATUS_SUCCESS;
        } else if (CLEARANCE_BOUNCED.equals(status)) {
            this.status = STATUS_FAILED;
        }
    }
    
    @Override
    public String getPaymentMethod() {
        return "Cheque";
    }
    
    @Override
    public boolean validate() {
        if (!super.validate()) return false;
        if (chequeNumber == null || chequeNumber.trim().isEmpty()) return false;
        if (bankName == null || bankName.trim().isEmpty()) return false;
        if (chequeDate == null || chequeDate.trim().isEmpty()) return false;
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) return false;
        return true;
    }
    
    // Getters and Setters
    public String getChequeNumber() {
        return chequeNumber;
    }
    
    public void setChequeNumber(String chequeNumber) {
        this.chequeNumber = chequeNumber;
    }
    
    public String getBankName() {
        return bankName;
    }
    
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
    
    public String getBranchName() {
        return branchName;
    }
    
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
    
    public String getChequeDate() {
        return chequeDate;
    }
    
    public void setChequeDate(String chequeDate) {
        this.chequeDate = chequeDate;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public String getClearanceStatus() {
        return clearanceStatus;
    }
    
    @Override
    public String toString() {
        return "Cheque Payment (" + bankName + ") - ₹" + amount + 
               " - Cheque #" + chequeNumber + " [" + clearanceStatus + "]";
    }
}
