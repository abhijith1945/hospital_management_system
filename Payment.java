import java.sql.Timestamp;

/**
 * Abstract base class for all payment types
 * Demonstrates Polymorphism - multiple payment methods with same interface
 */
public abstract class Payment {
    protected double amount;
    protected String transactionId;
    protected Timestamp paymentDate;
    protected String status; // Success, Failed, Pending
    
    // Status Constants
    public static final String STATUS_SUCCESS = "Success";
    public static final String STATUS_FAILED = "Failed";
    public static final String STATUS_PENDING = "Pending";
    
    // Constructors
    public Payment() {
        this.status = STATUS_PENDING;
        this.paymentDate = new Timestamp(System.currentTimeMillis());
    }
    
    public Payment(double amount) {
        this.amount = amount;
        this.status = STATUS_PENDING;
        this.paymentDate = new Timestamp(System.currentTimeMillis());
        this.transactionId = generateTransactionId();
    }
    
    /**
     * Abstract method that must be implemented by all concrete payment classes
     * This demonstrates POLYMORPHISM - same method name, different implementations
     */
    public abstract String processPayment();
    
    /**
     * Get payment method name
     * This method will be overridden by subclasses to return specific payment types
     */
    public abstract String getPaymentMethod();
    
    /**
     * Validate payment before processing
     * Can be overridden by subclasses for specific validation
     */
    public boolean validate() {
        return amount > 0;
    }
    
    /**
     * Generate unique transaction ID
     */
    protected String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    public Timestamp getPaymentDate() {
        return paymentDate;
    }
    
    public void setPaymentDate(Timestamp paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return getPaymentMethod() + " - ₹" + amount + " (" + status + ")";
    }
}
