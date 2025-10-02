import java.sql.Date;
import java.util.List;
import java.util.Calendar;

/**
 * Service layer for Medicine/Inventory operations
 */
public class InventoryService {
    private MedicineDAO medicineDAO;
    
    public InventoryService() {
        this.medicineDAO = new MedicineDAO();
    }
    
    /**
     * Add new medicine with validation
     */
    public int addMedicine(Medicine medicine) throws Exception {
        // Validate required fields
        if (medicine.getMedicineName() == null || medicine.getMedicineName().trim().isEmpty()) {
            throw new Exception("Medicine name is required");
        }
        if (medicine.getUnitPrice() <= 0) {
            throw new Exception("Unit price must be greater than 0");
        }
        if (medicine.getStockQuantity() < 0) {
            throw new Exception("Stock quantity cannot be negative");
        }
        
        // Set default reorder level
        if (medicine.getReorderLevel() == 0) {
            medicine.setReorderLevel(10);
        }
        
        return medicineDAO.addMedicine(medicine);
    }
    
    /**
     * Update medicine stock
     */
    public boolean updateStock(int medicineId, int quantity) throws Exception {
        Medicine medicine = medicineDAO.getMedicineById(medicineId);
        if (medicine == null) {
            throw new Exception("Medicine not found");
        }
        
        int newStock = medicine.getStockQuantity() + quantity;
        if (newStock < 0) {
            throw new Exception("Insufficient stock");
        }
        
        return medicineDAO.updateStock(medicineId, quantity);
    }
    
    /**
     * Get low stock medicines
     */
    public List<Medicine> getLowStockMedicines() throws Exception {
        return medicineDAO.getLowStockMedicines();
    }
    
    /**
     * Get expired medicines
     */
    public List<Medicine> getExpiredMedicines() throws Exception {
        List<Medicine> allMedicines = medicineDAO.getAllMedicines();
        Date today = new Date(System.currentTimeMillis());
        
        List<Medicine> expired = new java.util.ArrayList<>();
        for (Medicine medicine : allMedicines) {
            if (medicine.isExpired()) {
                expired.add(medicine);
            }
        }
        return expired;
    }
    
    /**
     * Get medicines expiring soon (within 30 days)
     */
    public List<Medicine> getExpiringSoonMedicines() throws Exception {
        List<Medicine> allMedicines = medicineDAO.getAllMedicines();
        
        List<Medicine> expiringSoon = new java.util.ArrayList<>();
        for (Medicine medicine : allMedicines) {
            if (medicine.isExpiringSoon(30)) {
                expiringSoon.add(medicine);
            }
        }
        return expiringSoon;
    }
    
    /**
     * Search medicines
     */
    public List<Medicine> searchMedicines(String keyword) throws Exception {
        if (keyword == null || keyword.trim().isEmpty()) {
            return medicineDAO.getAllMedicines();
        }
        return medicineDAO.searchMedicines(keyword.trim());
    }
    
    /**
     * Get medicine by ID
     */
    public Medicine getMedicineById(int medicineId) throws Exception {
        Medicine medicine = medicineDAO.getMedicineById(medicineId);
        if (medicine == null) {
            throw new Exception("Medicine not found with ID: " + medicineId);
        }
        return medicine;
    }
    
    /**
     * Get all medicines
     */
    public List<Medicine> getAllMedicines() throws Exception {
        return medicineDAO.getAllMedicines();
    }
    
    /**
     * Update medicine
     */
    public boolean updateMedicine(Medicine medicine) throws Exception {
        if (medicine.getMedicineId() == 0) {
            throw new Exception("Medicine ID is required");
        }
        
        Medicine existing = medicineDAO.getMedicineById(medicine.getMedicineId());
        if (existing == null) {
            throw new Exception("Medicine not found");
        }
        
        return medicineDAO.updateMedicine(medicine);
    }
    
    /**
     * Delete medicine
     */
    public boolean deleteMedicine(int medicineId) throws Exception {
        Medicine medicine = medicineDAO.getMedicineById(medicineId);
        if (medicine == null) {
            throw new Exception("Medicine not found");
        }
        return medicineDAO.deleteMedicine(medicineId);
    }
    
    /**
     * Check if medicine needs reordering
     */
    public boolean needsReorder(int medicineId) throws Exception {
        Medicine medicine = medicineDAO.getMedicineById(medicineId);
        if (medicine == null) {
            throw new Exception("Medicine not found");
        }
        return medicine.isLowStock();
    }
    
    /**
     * Get inventory statistics
     */
    public InventoryStats getInventoryStats() throws Exception {
        List<Medicine> allMedicines = medicineDAO.getAllMedicines();
        List<Medicine> lowStock = medicineDAO.getLowStockMedicines();
        
        int totalMedicines = allMedicines.size();
        int lowStockCount = lowStock.size();
        int expiredCount = 0;
        int expiringSoonCount = 0;
        double totalValue = 0.0;
        
        for (Medicine medicine : allMedicines) {
            totalValue += medicine.getStockQuantity() * medicine.getUnitPrice();
            if (medicine.isExpired()) expiredCount++;
            if (medicine.isExpiringSoon(30)) expiringSoonCount++;
        }
        
        return new InventoryStats(totalMedicines, lowStockCount, expiredCount, 
                                 expiringSoonCount, totalValue);
    }
    
    /**
     * Inner class for inventory statistics
     */
    public static class InventoryStats {
        public int totalMedicines;
        public int lowStockCount;
        public int expiredCount;
        public int expiringSoonCount;
        public double totalValue;
        
        public InventoryStats(int total, int lowStock, int expired, int expiringSoon, double value) {
            this.totalMedicines = total;
            this.lowStockCount = lowStock;
            this.expiredCount = expired;
            this.expiringSoonCount = expiringSoon;
            this.totalValue = value;
        }
    }
}
