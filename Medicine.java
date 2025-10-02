import java.sql.Date;
import java.sql.Timestamp;

public class Medicine {
    private int medicineId;
    private String medicineCode;
    private String medicineName;
    private String genericName;
    private String category;
    private String manufacturer;
    private String batchNumber;
    private double unitPrice;
    private int stockQuantity;
    private int reorderLevel;
    private Date expiryDate;
    private String dosageForm; // Tablet, Capsule, Syrup, Injection, etc.
    private String strength; // e.g., 500mg, 10ml
    private String description;
    private boolean isActive;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // Medicine Categories Constants
    public static final String CATEGORY_ANTIBIOTIC = "Antibiotic";
    public static final String CATEGORY_PAINKILLER = "Painkiller";
    public static final String CATEGORY_VITAMIN = "Vitamin";
    public static final String CATEGORY_ANTISEPTIC = "Antiseptic";
    public static final String CATEGORY_CARDIAC = "Cardiac";
    public static final String CATEGORY_DIABETES = "Diabetes";
    public static final String CATEGORY_OTHER = "Other";
    
    // Dosage Forms Constants
    public static final String FORM_TABLET = "Tablet";
    public static final String FORM_CAPSULE = "Capsule";
    public static final String FORM_SYRUP = "Syrup";
    public static final String FORM_INJECTION = "Injection";
    public static final String FORM_CREAM = "Cream";
    public static final String FORM_DROPS = "Drops";
    
    // Constructors
    public Medicine() {
        this.isActive = true;
    }
    
    public Medicine(int medicineId, String medicineCode, String medicineName, 
                   String genericName, String category, String manufacturer,
                   String batchNumber, double unitPrice, int stockQuantity, 
                   int reorderLevel, Date expiryDate, String dosageForm, 
                   String strength, String description) {
        this.medicineId = medicineId;
        this.medicineCode = medicineCode;
        this.medicineName = medicineName;
        this.genericName = genericName;
        this.category = category;
        this.manufacturer = manufacturer;
        this.batchNumber = batchNumber;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.reorderLevel = reorderLevel;
        this.expiryDate = expiryDate;
        this.dosageForm = dosageForm;
        this.strength = strength;
        this.description = description;
        this.isActive = true;
    }
    
    // Business methods
    public boolean isLowStock() {
        return stockQuantity <= reorderLevel;
    }
    
    public boolean isExpired() {
        if (expiryDate == null) return false;
        return expiryDate.before(new Date(System.currentTimeMillis()));
    }
    
    public boolean isExpiringSoon(int daysThreshold) {
        if (expiryDate == null) return false;
        long daysUntilExpiry = (expiryDate.getTime() - System.currentTimeMillis()) 
                               / (1000 * 60 * 60 * 24);
        return daysUntilExpiry <= daysThreshold && daysUntilExpiry >= 0;
    }
    
    public double calculateTotal(int quantity) {
        return unitPrice * quantity;
    }
    
    public void reduceStock(int quantity) {
        if (stockQuantity >= quantity) {
            stockQuantity -= quantity;
        }
    }
    
    public void addStock(int quantity) {
        stockQuantity += quantity;
    }
    
    // Getters and Setters
    public int getMedicineId() {
        return medicineId;
    }
    
    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }
    
    public String getMedicineCode() {
        return medicineCode;
    }
    
    public void setMedicineCode(String medicineCode) {
        this.medicineCode = medicineCode;
    }
    
    public String getMedicineName() {
        return medicineName;
    }
    
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }
    
    public String getGenericName() {
        return genericName;
    }
    
    public void setGenericName(String genericName) {
        this.genericName = genericName;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getManufacturer() {
        return manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public String getBatchNumber() {
        return batchNumber;
    }
    
    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }
    
    public double getUnitPrice() {
        return unitPrice;
    }
    
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
    
    public int getStockQuantity() {
        return stockQuantity;
    }
    
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    public int getReorderLevel() {
        return reorderLevel;
    }
    
    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }
    
    public Date getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public String getDosageForm() {
        return dosageForm;
    }
    
    public void setDosageForm(String dosageForm) {
        this.dosageForm = dosageForm;
    }
    
    public String getStrength() {
        return strength;
    }
    
    public void setStrength(String strength) {
        this.strength = strength;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return medicineName + " (" + strength + ") - " + dosageForm;
    }
}
