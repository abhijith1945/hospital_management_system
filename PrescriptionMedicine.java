public class PrescriptionMedicine {
    private int prescriptionMedicineId;
    private int prescriptionId;
    private int medicineId;
    private String medicineName; // For display
    private String dosage; // e.g., "500mg", "10ml"
    private String frequency; // e.g., "Twice daily", "Three times a day", "Once before sleep"
    private int duration; // in days
    private int quantity;
    private String instructions; // e.g., "Take after meals", "Take with water"
    
    // Frequency Constants
    public static final String FREQUENCY_ONCE_DAILY = "Once daily";
    public static final String FREQUENCY_TWICE_DAILY = "Twice daily";
    public static final String FREQUENCY_THREE_TIMES = "Three times a day";
    public static final String FREQUENCY_FOUR_TIMES = "Four times a day";
    public static final String FREQUENCY_AS_NEEDED = "As needed";
    public static final String FREQUENCY_BEFORE_SLEEP = "Before sleep";
    
    // Constructors
    public PrescriptionMedicine() {
    }
    
    public PrescriptionMedicine(int prescriptionMedicineId, int prescriptionId, 
                               int medicineId, String dosage, String frequency, 
                               int duration, int quantity, String instructions) {
        this.prescriptionMedicineId = prescriptionMedicineId;
        this.prescriptionId = prescriptionId;
        this.medicineId = medicineId;
        this.dosage = dosage;
        this.frequency = frequency;
        this.duration = duration;
        this.quantity = quantity;
        this.instructions = instructions;
    }
    
    // Business methods
    public int getTotalQuantity() {
        // Calculate based on frequency and duration
        int timesPerDay = getTimesPerDay();
        return timesPerDay * duration;
    }
    
    private int getTimesPerDay() {
        if (frequency == null) return 1;
        if (frequency.contains("Once")) return 1;
        if (frequency.contains("Twice")) return 2;
        if (frequency.contains("Three")) return 3;
        if (frequency.contains("Four")) return 4;
        return 1;
    }
    
    // Getters and Setters
    public int getPrescriptionMedicineId() {
        return prescriptionMedicineId;
    }
    
    public void setPrescriptionMedicineId(int prescriptionMedicineId) {
        this.prescriptionMedicineId = prescriptionMedicineId;
    }
    
    public int getPrescriptionId() {
        return prescriptionId;
    }
    
    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }
    
    public int getMedicineId() {
        return medicineId;
    }
    
    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }
    
    public String getMedicineName() {
        return medicineName;
    }
    
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }
    
    public String getDosage() {
        return dosage;
    }
    
    public void setDosage(String dosage) {
        this.dosage = dosage;
    }
    
    public String getFrequency() {
        return frequency;
    }
    
    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String getInstructions() {
        return instructions;
    }
    
    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
    
    @Override
    public String toString() {
        return medicineName + " - " + dosage + " (" + frequency + " for " + duration + " days)";
    }
}
