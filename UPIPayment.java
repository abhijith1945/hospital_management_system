/**
 * UPI Payment Implementation (Unified Payments Interface)
 * Demonstrates POLYMORPHISM - Concrete implementation of abstract Payment class
 */
public class UPIPayment extends Payment {
    private String upiId;
    private String appName; // PhonePe, GooglePay, Paytm, BHIM, etc.
    private String referenceNumber;
    
    // UPI App Constants
    public static final String APP_PHONEPE = "PhonePe";
    public static final String APP_GOOGLEPAY = "GooglePay";
    public static final String APP_PAYTM = "Paytm";
    public static final String APP_BHIM = "BHIM";
    public static final String APP_AMAZON_PAY = "AmazonPay";
    
    // Constructors
    public UPIPayment() {
        super();
    }
    
    public UPIPayment(double amount) {
        super(amount);
    }
    
    public UPIPayment(double amount, String upiId, String appName) {
        super(amount);
        this.upiId = upiId;
        this.appName = appName;
    }
    
    /**
     * Process UPI payment - validates UPI ID and processes payment
     * Overrides abstract method from Payment class
     */
    @Override
    public String processPayment() {
        if (!validate()) {
            this.status = STATUS_FAILED;
            return "Payment failed: Invalid UPI ID";
        }
        
        // Simulate UPI transaction
        this.referenceNumber = "UPI" + System.currentTimeMillis();
        this.status = STATUS_SUCCESS;
        
        return "UPI payment processed successfully via " + appName +
               "\nTransaction ID: " + transactionId +
               "\nUPI Reference: " + referenceNumber +
               "\nUPI ID: " + upiId;
    }
    
    @Override
    public String getPaymentMethod() {
        return "UPI";
    }
    
    @Override
    public boolean validate() {
        if (!super.validate()) return false;
        if (upiId == null || upiId.trim().isEmpty()) return false;
        // Basic UPI ID validation (should contain @)
        if (!upiId.contains("@")) return false;
        return true;
    }
    
    // Getters and Setters
    public String getUpiId() {
        return upiId;
    }
    
    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }
    
    public String getAppName() {
        return appName;
    }
    
    public void setAppName(String appName) {
        this.appName = appName;
    }
    
    public String getReferenceNumber() {
        return referenceNumber;
    }
    
    @Override
    public String toString() {
        return "UPI Payment (" + appName + ") - ₹" + amount + " - " + upiId;
    }
}
