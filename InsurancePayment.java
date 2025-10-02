/**
 * Insurance Payment Implementation
 * Demonstrates POLYMORPHISM - Concrete implementation of abstract Payment class
 */
public class InsurancePayment extends Payment {
    private String insuranceProvider;
    private String policyNumber;
    private String claimNumber;
    private double coveredAmount;
    private double copayAmount;
    private String authorizationNumber;
    private String approvedBy;
    
    // Constructors
    public InsurancePayment() {
        super();
    }
    
    public InsurancePayment(double amount) {
        super(amount);
    }
    
    public InsurancePayment(double amount, String insuranceProvider, String policyNumber,
                           double coveredAmount, double copayAmount) {
        super(amount);
        this.insuranceProvider = insuranceProvider;
        this.policyNumber = policyNumber;
        this.coveredAmount = coveredAmount;
        this.copayAmount = copayAmount;
    }
    
    /**
     * Process insurance payment - validates policy and processes claim
     * Overrides abstract method from Payment class
     */
    @Override
    public String processPayment() {
        if (!validate()) {
            this.status = STATUS_FAILED;
            return "Payment failed: Invalid insurance details";
        }
        
        // Check if covered amount + copay = total amount
        if (coveredAmount + copayAmount < amount) {
            this.status = STATUS_FAILED;
            return "Payment failed: Insurance coverage insufficient. " +
                   "Covered: ₹" + coveredAmount + ", Co-pay: ₹" + copayAmount + 
                   ", Required: ₹" + amount;
        }
        
        // Simulate insurance authorization
        this.authorizationNumber = "AUTH-INS-" + System.currentTimeMillis();
        this.claimNumber = "CLM-" + System.currentTimeMillis();
        this.status = STATUS_SUCCESS;
        
        return "Insurance payment processed successfully." +
               "\nTransaction ID: " + transactionId +
               "\nClaim Number: " + claimNumber +
               "\nAuthorization: " + authorizationNumber +
               "\nInsurance Provider: " + insuranceProvider +
               "\nPolicy: " + policyNumber +
               "\nCovered Amount: ₹" + coveredAmount +
               "\nCo-pay: ₹" + copayAmount;
    }
    
    @Override
    public String getPaymentMethod() {
        return "Insurance";
    }
    
    @Override
    public boolean validate() {
        if (!super.validate()) return false;
        if (insuranceProvider == null || insuranceProvider.trim().isEmpty()) return false;
        if (policyNumber == null || policyNumber.trim().isEmpty()) return false;
        if (coveredAmount < 0 || copayAmount < 0) return false;
        return true;
    }
    
    // Getters and Setters
    public String getInsuranceProvider() {
        return insuranceProvider;
    }
    
    public void setInsuranceProvider(String insuranceProvider) {
        this.insuranceProvider = insuranceProvider;
    }
    
    public String getPolicyNumber() {
        return policyNumber;
    }
    
    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }
    
    public String getClaimNumber() {
        return claimNumber;
    }
    
    public double getCoveredAmount() {
        return coveredAmount;
    }
    
    public void setCoveredAmount(double coveredAmount) {
        this.coveredAmount = coveredAmount;
    }
    
    public double getCopayAmount() {
        return copayAmount;
    }
    
    public void setCopayAmount(double copayAmount) {
        this.copayAmount = copayAmount;
    }
    
    public String getAuthorizationNumber() {
        return authorizationNumber;
    }
    
    public String getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    @Override
    public String toString() {
        return "Insurance Payment (" + insuranceProvider + ") - ₹" + amount + 
               " (Covered: ₹" + coveredAmount + ", Co-pay: ₹" + copayAmount + ")";
    }
}
