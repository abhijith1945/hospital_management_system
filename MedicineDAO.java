import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Medicine entity
 */
public class MedicineDAO {
    
    public int addMedicine(Medicine med) throws SQLException {
        // Generate medicine code BEFORE try-with-resources to prevent connection closing bug
        if (med.getMedicineCode() == null || med.getMedicineCode().isEmpty()) {
            med.setMedicineCode(generateMedicineCode());
        }
        
        String sql = "INSERT INTO medicines (medicine_code, medicine_name, generic_name, " +
                    "category, manufacturer, unit_price, stock_quantity, reorder_level, " +
                    "dosage_form, strength, batch_number, expiry_date, storage_conditions, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, med.getMedicineCode());
            pstmt.setString(2, med.getMedicineName());
            pstmt.setString(3, med.getGenericName());
            pstmt.setString(4, med.getCategory());
            pstmt.setString(5, med.getManufacturer());
            pstmt.setDouble(6, med.getUnitPrice());
            pstmt.setInt(7, med.getStockQuantity());
            pstmt.setInt(8, med.getReorderLevel());
            pstmt.setString(9, med.getDosageForm());
            pstmt.setString(10, med.getStrength());
            pstmt.setString(11, med.getBatchNumber());
            pstmt.setDate(12, med.getExpiryDate());
            pstmt.setString(13, ""); // med.getStorageConditions() - method doesn't exist
            pstmt.setString(14, "Active"); // med.getStatus() - method doesn't exist
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        med.setMedicineId(id);
                        return id;
                    }
                }
            }
        }
        return 0;
    }
    
    public Medicine getMedicineById(int id) throws SQLException {
        String sql = "SELECT * FROM medicines WHERE medicine_id = ? AND is_deleted = FALSE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }
        }
        return null;
    }
    
    public List<Medicine> getAllMedicines() throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE is_deleted = FALSE ORDER BY medicine_name";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapResultSet(rs));
        }
        return list;
    }
    
    public List<Medicine> getLowStockMedicines() throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE stock_quantity <= reorder_level " +
                    "AND is_deleted = FALSE ORDER BY stock_quantity";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapResultSet(rs));
        }
        return list;
    }
    
    public List<Medicine> searchMedicines(String keyword) throws SQLException {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE (medicine_name LIKE ? OR generic_name LIKE ? " +
                    "OR medicine_code LIKE ?) AND is_deleted = FALSE ORDER BY medicine_name";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String pattern = "%" + keyword + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            pstmt.setString(3, pattern);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    public boolean updateMedicine(Medicine med) throws SQLException {
        String sql = "UPDATE medicines SET medicine_name = ?, generic_name = ?, category = ?, " +
                    "manufacturer = ?, unit_price = ?, stock_quantity = ?, reorder_level = ?, " +
                    "dosage_form = ?, strength = ?, batch_number = ?, expiry_date = ?, " +
                    "storage_conditions = ?, status = ?, updated_at = CURRENT_TIMESTAMP " +
                    "WHERE medicine_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, med.getMedicineName());
            pstmt.setString(2, med.getGenericName());
            pstmt.setString(3, med.getCategory());
            pstmt.setString(4, med.getManufacturer());
            pstmt.setDouble(5, med.getUnitPrice());
            pstmt.setInt(6, med.getStockQuantity());
            pstmt.setInt(7, med.getReorderLevel());
            pstmt.setString(8, med.getDosageForm());
            pstmt.setString(9, med.getStrength());
            pstmt.setString(10, med.getBatchNumber());
            pstmt.setDate(11, med.getExpiryDate());
            pstmt.setString(12, ""); // med.getStorageConditions() - method doesn't exist
            pstmt.setString(13, "Active"); // med.getStatus() - method doesn't exist
            pstmt.setInt(14, med.getMedicineId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updateStock(int medicineId, int quantity) throws SQLException {
        String sql = "UPDATE medicines SET stock_quantity = stock_quantity + ?, " +
                    "updated_at = CURRENT_TIMESTAMP WHERE medicine_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, quantity);
            pstmt.setInt(2, medicineId);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private String generateMedicineCode() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(medicine_code, 5) AS UNSIGNED)) FROM medicines";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return String.format("MED-%05d", rs.getInt(1) + 1);
            }
        }
        return "MED-00001";
    }
    
    public boolean deleteMedicine(int medicineId) throws SQLException {
        String sql = "UPDATE medicines SET is_deleted = TRUE WHERE medicine_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, medicineId);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private Medicine mapResultSet(ResultSet rs) throws SQLException {
        Medicine m = new Medicine();
        m.setMedicineId(rs.getInt("medicine_id"));
        m.setMedicineCode(rs.getString("medicine_code"));
        m.setMedicineName(rs.getString("medicine_name"));
        m.setGenericName(rs.getString("generic_name"));
        m.setCategory(rs.getString("category"));
        m.setManufacturer(rs.getString("manufacturer"));
        m.setUnitPrice(rs.getDouble("unit_price"));
        m.setStockQuantity(rs.getInt("stock_quantity"));
        m.setReorderLevel(rs.getInt("reorder_level"));
        m.setDosageForm(rs.getString("dosage_form"));
        m.setStrength(rs.getString("strength"));
        m.setBatchNumber(rs.getString("batch_number"));
        m.setExpiryDate(rs.getDate("expiry_date"));
        // m.setStorageConditions(rs.getString("storage_conditions")); // method doesn't exist
        // m.setStatus(rs.getString("status")); // method doesn't exist
        m.setCreatedAt(rs.getTimestamp("created_at"));
        m.setUpdatedAt(rs.getTimestamp("updated_at"));
        return m;
    }
}
