/**
 * Card Payment Implementation (Credit/Debit Cards)
 * Demonstrates POLYMORPHISM - Concrete implementation of abstract Payment class
 */
public class CardPayment extends Payment {
    private String cardNumber;
    private String cardHolderName;
    private String cardType; // VISA, MasterCard, AMEX, Discover
    private String expiryDate;
    private String cvv;
    private String authorizationCode;
    
    // Card Type Constants
    public static final String CARD_VISA = "VISA";
    public static final String CARD_MASTERCARD = "MasterCard";
    public static final String CARD_AMEX = "American Express";
    public static final String CARD_DISCOVER = "Discover";
    
    // Constructors
    public CardPayment() {
        super();
    }
    
    public CardPayment(double amount) {
        super(amount);
    }
    
    public CardPayment(double amount, String cardNumber, String cardHolderName, 
                      String cardType, String expiryDate, String cvv) {
        super(amount);
        this.cardNumber = maskCardNumber(cardNumber);
        this.cardHolderName = cardHolderName;
        this.cardType = cardType;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }
    
    /**
     * Process card payment - validates card details and processes payment
     * Overrides abstract method from Payment class
     */
    @Override
    public String processPayment() {
        if (!validate()) {
            this.status = STATUS_FAILED;
            return "Payment failed: Invalid card details";
        }
        
        // Simulate card authorization
        this.authorizationCode = "AUTH" + System.currentTimeMillis();
        this.status = STATUS_SUCCESS;
        
        return "Card payment processed successfully." +
               "\nTransaction ID: " + transactionId +
               "\nAuthorization Code: " + authorizationCode +
               "\nCard: " + cardType + " ending in " + getLastFourDigits();
    }
    
    @Override
    public String getPaymentMethod() {
        return "Card";
    }
    
    @Override
    public boolean validate() {
        if (!super.validate()) return false;
        if (cardNumber == null || cardNumber.length() < 13) return false;
        if (cardHolderName == null || cardHolderName.trim().isEmpty()) return false;
        if (expiryDate == null || expiryDate.trim().isEmpty()) return false;
        if (cvv == null || cvv.length() != 3) return false;
        return true;
    }
    
    // Business methods
    private String maskCardNumber(String cardNum) {
        if (cardNum == null || cardNum.length() < 13) return cardNum;
        int length = cardNum.length();
        return "**** **** **** " + cardNum.substring(length - 4);
    }
    
    private String getLastFourDigits() {
        if (cardNumber == null || cardNumber.length() < 4) return "****";
        return cardNumber.substring(cardNumber.length() - 4);
    }
    
    // Getters and Setters
    public String getCardNumber() {
        return cardNumber;
    }
    
    public void setCardNumber(String cardNumber) {
        this.cardNumber = maskCardNumber(cardNumber);
    }
    
    public String getCardHolderName() {
        return cardHolderName;
    }
    
    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }
    
    public String getCardType() {
        return cardType;
    }
    
    public void setCardType(String cardType) {
        this.cardType = cardType;
    }
    
    public String getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public String getCvv() {
        return cvv;
    }
    
    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
    
    public String getAuthorizationCode() {
        return authorizationCode;
    }
    
    @Override
    public String toString() {
        return "Card Payment (" + cardType + ") - ₹" + amount + " - " + cardNumber;
    }
}
