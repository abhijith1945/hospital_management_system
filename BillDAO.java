import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Bill entity
 * Matches our simplified database schema
 */
public class BillDAO {
    
    public int addBill(Bill bill) throws SQLException {
        // Use our actual database columns: subtotal, tax, discount, total_amount, payment_method, payment_status
        String sql = "INSERT INTO bills (patient_id, bill_date, subtotal, tax, discount, " +
                    "total_amount, payment_method, payment_status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, bill.getPatientId());
            pstmt.setDate(2, bill.getBillDate());
            pstmt.setDouble(3, bill.getTotalAmount()); // Use totalAmount for subtotal
            pstmt.setDouble(4, bill.getTaxAmount());
            pstmt.setDouble(5, bill.getDiscountAmount());
            pstmt.setDouble(6, bill.getNetAmount()); // Use netAmount for total_amount
            pstmt.setString(7, bill.getPaymentMethod());
            pstmt.setString(8, bill.getPaymentStatus());
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        bill.setBillId(id);
                        return id;
                    }
                }
            }
        }
        return 0;
    }
    
    public Bill getBillById(int id) throws SQLException {
        String sql = "SELECT * FROM bills WHERE bill_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }
        }
        return null;
    }
    
    public List<Bill> getBillsByPatient(int patientId) throws SQLException {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT * FROM bills WHERE patient_id = ? " +
                    "ORDER BY bill_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, patientId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    public List<Bill> getPendingBills() throws SQLException {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT * FROM bills WHERE payment_status = 'Pending' " +
                    "ORDER BY bill_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapResultSet(rs));
        }
        return list;
    }
    
    public boolean updateBill(Bill bill) throws SQLException {
        String sql = "UPDATE bills SET subtotal = ?, tax = ?, discount = ?, " +
                    "total_amount = ?, payment_status = ?, payment_method = ? " +
                    "WHERE bill_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, bill.getTotalAmount());
            pstmt.setDouble(2, bill.getTaxAmount());
            pstmt.setDouble(3, bill.getDiscountAmount());
            pstmt.setDouble(4, bill.getNetAmount());
            pstmt.setString(5, bill.getPaymentStatus());
            pstmt.setString(6, bill.getPaymentMethod());
            pstmt.setInt(7, bill.getBillId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean makePayment(int billId, double amount, String paymentMethod) throws SQLException {
        String sql = "UPDATE bills SET paid_amount = paid_amount + ?, " +
                    "balance_amount = balance_amount - ?, payment_method = ?, " +
                    "payment_status = CASE WHEN balance_amount - ? <= 0 THEN 'Paid' ELSE 'Partial' END, " +
                    "updated_at = CURRENT_TIMESTAMP WHERE bill_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setDouble(2, amount);
            pstmt.setString(3, paymentMethod);
            pstmt.setDouble(4, amount);
            pstmt.setInt(5, billId);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private String generateBillNumber() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(bill_number, 6) AS UNSIGNED)) FROM bills";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return String.format("BILL-%06d", rs.getInt(1) + 1);
            }
        }
        return "BILL-000001";
    }
    
    private Bill mapResultSet(ResultSet rs) throws SQLException {
        Bill b = new Bill();
        b.setBillId(rs.getInt("bill_id"));
        b.setPatientId(rs.getInt("patient_id"));
        b.setBillDate(rs.getDate("bill_date"));
        b.setTotalAmount(rs.getDouble("subtotal"));
        b.setTaxAmount(rs.getDouble("tax"));
        b.setDiscountAmount(rs.getDouble("discount"));
        b.setNetAmount(rs.getDouble("total_amount"));
        b.setPaymentStatus(rs.getString("payment_status"));
        b.setPaymentMethod(rs.getString("payment_method"));
        return b;
    }
}
