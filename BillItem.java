public class BillItem {
    private int billItemId;
    private int billId;
    private String itemType; // Consultation, Medicine, Test, Procedure, Room Charges, etc.
    private String description;
    private int quantity;
    private double unitPrice;
    private double amount;
    
    // Item Types Constants
    public static final String TYPE_CONSULTATION = "Consultation";
    public static final String TYPE_MEDICINE = "Medicine";
    public static final String TYPE_LAB_TEST = "Lab Test";
    public static final String TYPE_PROCEDURE = "Procedure";
    public static final String TYPE_ROOM_CHARGES = "Room Charges";
    public static final String TYPE_SURGERY = "Surgery";
    public static final String TYPE_DIAGNOSTIC = "Diagnostic";
    public static final String TYPE_OTHER = "Other";
    
    // Constructors
    public BillItem() {
    }
    
    public BillItem(int billItemId, int billId, String itemType, String description,
                   int quantity, double unitPrice, double amount) {
        this.billItemId = billItemId;
        this.billId = billId;
        this.itemType = itemType;
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.amount = amount;
    }
    
    // Business methods
    public void calculateAmount() {
        this.amount = this.quantity * this.unitPrice;
    }
    
    // Getters and Setters
    public int getBillItemId() {
        return billItemId;
    }
    
    public void setBillItemId(int billItemId) {
        this.billItemId = billItemId;
    }
    
    public int getBillId() {
        return billId;
    }
    
    public void setBillId(int billId) {
        this.billId = billId;
    }
    
    public String getItemType() {
        return itemType;
    }
    
    public void setItemType(String itemType) {
        this.itemType = itemType;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        calculateAmount(); // Recalculate amount when quantity changes
    }
    
    public double getUnitPrice() {
        return unitPrice;
    }
    
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
        calculateAmount(); // Recalculate amount when price changes
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    @Override
    public String toString() {
        return itemType + " - " + description + " (Qty: " + quantity + " x ₹" + unitPrice + " = ₹" + amount + ")";
    }
}
