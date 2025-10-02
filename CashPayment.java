/**
 * Cash Payment Implementation
 * Demonstrates POLYMORPHISM - Concrete implementation of abstract Payment class
 */
public class CashPayment extends Payment {
    private double receivedAmount;
    private double changeAmount;
    private String receivedBy;
    
    // Constructors
    public CashPayment() {
        super();
    }
    
    public CashPayment(double amount) {
        super(amount);
    }
    
    public CashPayment(double amount, double receivedAmount, String receivedBy) {
        super(amount);
        this.receivedAmount = receivedAmount;
        this.receivedBy = receivedBy;
        calculateChange();
    }
    
    /**
     * Process cash payment - calculates change and marks as success
     * Overrides abstract method from Payment class
     */
    @Override
    public String processPayment() {
        if (!validate()) {
            this.status = STATUS_FAILED;
            return "Payment failed: Invalid amount";
        }
        
        if (receivedAmount < amount) {
            this.status = STATUS_FAILED;
            return "Payment failed: Insufficient cash. Required: ₹" + amount + ", Received: ₹" + receivedAmount;
        }
        
        calculateChange();
        this.status = STATUS_SUCCESS;
        return "Cash payment processed successfully. Transaction ID: " + transactionId + 
               ". Change: ₹" + changeAmount;
    }
    
    @Override
    public String getPaymentMethod() {
        return "Cash";
    }
    
    @Override
    public boolean validate() {
        return super.validate() && receivedAmount >= amount;
    }
    
    // Business methods
    private void calculateChange() {
        this.changeAmount = receivedAmount - amount;
    }
    
    // Getters and Setters
    public double getReceivedAmount() {
        return receivedAmount;
    }
    
    public void setReceivedAmount(double receivedAmount) {
        this.receivedAmount = receivedAmount;
        calculateChange();
    }
    
    public double getChangeAmount() {
        return changeAmount;
    }
    
    public String getReceivedBy() {
        return receivedBy;
    }
    
    public void setReceivedBy(String receivedBy) {
        this.receivedBy = receivedBy;
    }
    
    @Override
    public String toString() {
        return "Cash Payment - ₹" + amount + " (Received: ₹" + receivedAmount + ", Change: ₹" + changeAmount + ")";
    }
}
