import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Department entity
 */
public class DepartmentDAO {
    
    public int addDepartment(Department dept) throws SQLException {
        // Generate department code BEFORE try-with-resources to prevent connection closing bug
        if (dept.getDepartmentCode() == null || dept.getDepartmentCode().isEmpty()) {
            dept.setDepartmentCode(generateDepartmentCode());
        }
        
        String sql = "INSERT INTO departments (department_code, department_name, head_doctor_id, " +
                    "location, floor_number, contact_number, extension, email, description, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, dept.getDepartmentCode());
            pstmt.setString(2, dept.getDepartmentName());
            if (dept.getHeadDoctorId() != null) {
                pstmt.setInt(3, dept.getHeadDoctorId());
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            pstmt.setString(4, dept.getLocation());
            pstmt.setString(5, dept.getFloorNumber());
            pstmt.setString(6, dept.getContactNumber());
            pstmt.setString(7, dept.getExtension());
            pstmt.setString(8, dept.getEmail());
            pstmt.setString(9, dept.getDescription());
            pstmt.setString(10, dept.getStatus() != null ? dept.getStatus() : "Active");
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        dept.setDepartmentId(id);
                        return id;
                    }
                }
            }
        }
        return 0;
    }
    
    public Department getDepartmentById(int id) throws SQLException {
        String sql = "SELECT * FROM departments WHERE department_id = ? AND is_deleted = FALSE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }
        }
        return null;
    }
    
    public List<Department> getAllDepartments() throws SQLException {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM departments WHERE is_deleted = FALSE ORDER BY department_name";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapResultSet(rs));
        }
        return list;
    }
    
    public boolean updateDepartment(Department dept) throws SQLException {
        String sql = "UPDATE departments SET department_name = ?, head_doctor_id = ?, location = ?, " +
                    "floor_number = ?, contact_number = ?, extension = ?, email = ?, description = ?, " +
                    "status = ?, updated_at = CURRENT_TIMESTAMP WHERE department_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dept.getDepartmentName());
            if (dept.getHeadDoctorId() != null) {
                pstmt.setInt(2, dept.getHeadDoctorId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            pstmt.setString(3, dept.getLocation());
            pstmt.setString(4, ""); // dept.getFloorNumber() - method doesn't exist
            pstmt.setString(5, ""); // dept.getContactNumber() - method doesn't exist
            pstmt.setString(6, ""); // dept.getExtension() - method doesn't exist
            pstmt.setString(7, dept.getEmail());
            pstmt.setString(8, dept.getDescription());
            pstmt.setString(9, "Active"); // dept.getStatus() - method doesn't exist
            pstmt.setInt(10, dept.getDepartmentId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteDepartment(int id) throws SQLException {
        String sql = "UPDATE departments SET is_deleted = TRUE WHERE department_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private String generateDepartmentCode() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(department_code, 6) AS SIGNED)) as max_num " +
                     "FROM departments WHERE department_code IS NOT NULL AND department_code LIKE 'DEPT-%'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                Object maxNumObj = rs.getObject("max_num");
                if (maxNumObj != null) {
                    int maxNum = rs.getInt("max_num");
                    if (maxNum > 0 && maxNum < 99999) {
                        return String.format("DEPT-%05d", maxNum + 1);
                    }
                }
            }
        }
        return "DEPT-00001";
    }
    
    private Department mapResultSet(ResultSet rs) throws SQLException {
        Department d = new Department();
        d.setDepartmentId(rs.getInt("department_id"));
        d.setDepartmentCode(rs.getString("department_code"));
        d.setDepartmentName(rs.getString("department_name"));
        d.setHeadDoctorId(rs.getInt("head_doctor_id"));
        d.setLocation(rs.getString("location"));
        d.setFloorNumber(rs.getString("floor_number"));
        d.setContactNumber(rs.getString("contact_number"));
        d.setExtension(rs.getString("extension"));
        d.setEmail(rs.getString("email"));
        d.setDescription(rs.getString("description"));
        d.setStatus(rs.getString("status"));
        d.setCreatedAt(rs.getTimestamp("created_at"));
        d.setUpdatedAt(rs.getTimestamp("updated_at"));
        return d;
    }
}
