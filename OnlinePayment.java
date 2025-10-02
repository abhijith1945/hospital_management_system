/**
 * Online Payment Implementation (Net Banking, Wallets)
 * Demonstrates POLYMORPHISM - Concrete implementation of abstract Payment class
 */
public class OnlinePayment extends Payment {
    private String paymentGateway; // Razorpay, PayU, Paytm, Instamojo, etc.
    private String email;
    private String phoneNumber;
    private String orderId;
    private String gatewayTransactionId;
    private String paymentMode; // Net Banking, Wallet, EMI
    
    // Payment Gateway Constants
    public static final String GATEWAY_RAZORPAY = "Razorpay";
    public static final String GATEWAY_PAYU = "PayU";
    public static final String GATEWAY_PAYTM = "Paytm";
    public static final String GATEWAY_INSTAMOJO = "Instamojo";
    public static final String GATEWAY_CASHFREE = "Cashfree";
    
    // Payment Mode Constants
    public static final String MODE_NET_BANKING = "Net Banking";
    public static final String MODE_WALLET = "Wallet";
    public static final String MODE_EMI = "EMI";
    
    // Constructors
    public OnlinePayment() {
        super();
    }
    
    public OnlinePayment(double amount) {
        super(amount);
    }
    
    public OnlinePayment(double amount, String paymentGateway, String email, 
                        String phoneNumber, String paymentMode) {
        super(amount);
        this.paymentGateway = paymentGateway;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.paymentMode = paymentMode;
        this.orderId = generateOrderId();
    }
    
    /**
     * Process online payment through payment gateway
     * Overrides abstract method from Payment class
     */
    @Override
    public String processPayment() {
        if (!validate()) {
            this.status = STATUS_FAILED;
            return "Payment failed: Invalid payment details";
        }
        
        // Simulate online payment processing
        this.gatewayTransactionId = paymentGateway.toUpperCase() + "_" + System.currentTimeMillis();
        this.status = STATUS_SUCCESS;
        
        return "Online payment processed successfully via " + paymentGateway +
               "\nTransaction ID: " + transactionId +
               "\nGateway Transaction ID: " + gatewayTransactionId +
               "\nOrder ID: " + orderId +
               "\nPayment Mode: " + paymentMode +
               "\nEmail: " + email +
               "\nAmount: ₹" + amount;
    }
    
    @Override
    public String getPaymentMethod() {
        return "Online";
    }
    
    @Override
    public boolean validate() {
        if (!super.validate()) return false;
        if (paymentGateway == null || paymentGateway.trim().isEmpty()) return false;
        if (email == null || !email.contains("@")) return false;
        if (phoneNumber == null || phoneNumber.length() < 10) return false;
        return true;
    }
    
    // Business methods
    private String generateOrderId() {
        return "ORD" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getPaymentGateway() {
        return paymentGateway;
    }
    
    public void setPaymentGateway(String paymentGateway) {
        this.paymentGateway = paymentGateway;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getOrderId() {
        return orderId;
    }
    
    public String getGatewayTransactionId() {
        return gatewayTransactionId;
    }
    
    public String getPaymentMode() {
        return paymentMode;
    }
    
    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
    
    @Override
    public String toString() {
        return "Online Payment (" + paymentGateway + " - " + paymentMode + ") - ₹" + amount;
    }
}
