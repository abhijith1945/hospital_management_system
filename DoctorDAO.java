import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Doctor entity
 * Provides CRUD operations for doctor management
 */
public class DoctorDAO {
    
    /**
     * Add a new doctor to the database
     */
    public int addDoctor(Doctor doctor) throws SQLException {
        // Generate doctor code BEFORE try-with-resources to prevent connection closing bug
        if (doctor.getDoctorCode() == null || doctor.getDoctorCode().isEmpty()) {
            doctor.setDoctorCode(generateDoctorCode());
        }
        
        String sql = "INSERT INTO doctors (doctor_code, first_name, last_name, specialization, " +
                    "qualification, license_number, email, phone_number, consultation_fee, " +
                    "years_of_experience, department_id, joining_date, availability_monday, " +
                    "availability_tuesday, availability_wednesday, availability_thursday, " +
                    "availability_friday, availability_saturday, availability_sunday, " +
                    "shift_start_time, shift_end_time, room_number, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, doctor.getDoctorCode());
            pstmt.setString(2, doctor.getFirstName());
            pstmt.setString(3, doctor.getLastName());
            pstmt.setString(4, doctor.getSpecialization());
            pstmt.setString(5, doctor.getQualification());
            pstmt.setString(6, doctor.getLicenseNumber());
            pstmt.setString(7, doctor.getEmail());
            pstmt.setString(8, doctor.getPhoneNumber());
            pstmt.setDouble(9, doctor.getConsultationFee());
            pstmt.setInt(10, doctor.getYearsOfExperience());
            
            // departmentId is int, check for 0 instead of null
            if (doctor.getDepartmentId() > 0) {
                pstmt.setInt(11, doctor.getDepartmentId());
            } else {
                pstmt.setNull(11, Types.INTEGER);
            }
            
            pstmt.setDate(12, doctor.getJoiningDate());
            pstmt.setBoolean(13, doctor.isAvailableMonday());
            pstmt.setBoolean(14, doctor.isAvailableTuesday());
            pstmt.setBoolean(15, doctor.isAvailableWednesday());
            pstmt.setBoolean(16, doctor.isAvailableThursday());
            pstmt.setBoolean(17, doctor.isAvailableFriday());
            pstmt.setBoolean(18, doctor.isAvailableSaturday());
            pstmt.setBoolean(19, doctor.isAvailableSunday());
            pstmt.setTime(20, doctor.getShiftStartTime());
            pstmt.setTime(21, doctor.getShiftEndTime());
            pstmt.setString(22, doctor.getRoomNumber());
            pstmt.setString(23, doctor.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        doctor.setDoctorId(id);
                        return id;
                    }
                }
            }
        }
        return 0;
    }
    
    /**
     * Get doctor by ID
     */
    public Doctor getDoctorById(int doctorId) throws SQLException {
        String sql = "SELECT * FROM doctors WHERE doctor_id = ? AND is_deleted = FALSE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, doctorId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDoctor(rs);
                }
            }
        }
        return null;
    }
    
    /**
     * Get doctor by code
     */
    public Doctor getDoctorByCode(String doctorCode) throws SQLException {
        String sql = "SELECT * FROM doctors WHERE doctor_code = ? AND is_deleted = FALSE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, doctorCode);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDoctor(rs);
                }
            }
        }
        return null;
    }
    
    /**
     * Get all doctors
     */
    public List<Doctor> getAllDoctors() throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE is_deleted = FALSE ORDER BY first_name, last_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                doctors.add(mapResultSetToDoctor(rs));
            }
        }
        return doctors;
    }
    
    /**
     * Get doctors by specialization
     */
    public List<Doctor> getDoctorsBySpecialization(String specialization) throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE specialization = ? AND is_deleted = FALSE " +
                    "ORDER BY first_name, last_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, specialization);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    doctors.add(mapResultSetToDoctor(rs));
                }
            }
        }
        return doctors;
    }
    
    /**
     * Get doctors by department
     */
    public List<Doctor> getDoctorsByDepartment(int departmentId) throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE department_id = ? AND is_deleted = FALSE " +
                    "ORDER BY first_name, last_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, departmentId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    doctors.add(mapResultSetToDoctor(rs));
                }
            }
        }
        return doctors;
    }
    
    /**
     * Search doctors by name or specialization
     */
    public List<Doctor> searchDoctors(String keyword) throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE (first_name LIKE ? OR last_name LIKE ? " +
                    "OR specialization LIKE ? OR doctor_code LIKE ?) AND is_deleted = FALSE " +
                    "ORDER BY first_name, last_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    doctors.add(mapResultSetToDoctor(rs));
                }
            }
        }
        return doctors;
    }
    
    /**
     * Update doctor information
     */
    public boolean updateDoctor(Doctor doctor) throws SQLException {
        String sql = "UPDATE doctors SET first_name = ?, last_name = ?, specialization = ?, " +
                    "qualification = ?, license_number = ?, email = ?, phone_number = ?, " +
                    "consultation_fee = ?, years_of_experience = ?, department_id = ?, " +
                    "availability_monday = ?, availability_tuesday = ?, availability_wednesday = ?, " +
                    "availability_thursday = ?, availability_friday = ?, availability_saturday = ?, " +
                    "availability_sunday = ?, shift_start_time = ?, shift_end_time = ?, " +
                    "room_number = ?, status = ?, updated_at = CURRENT_TIMESTAMP " +
                    "WHERE doctor_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, doctor.getFirstName());
            pstmt.setString(2, doctor.getLastName());
            pstmt.setString(3, doctor.getSpecialization());
            pstmt.setString(4, doctor.getQualification());
            pstmt.setString(5, doctor.getLicenseNumber());
            pstmt.setString(6, doctor.getEmail());
            pstmt.setString(7, doctor.getPhoneNumber());
            pstmt.setDouble(8, doctor.getConsultationFee());
            pstmt.setInt(9, doctor.getYearsOfExperience());
            
            // departmentId is int, check for 0 instead of null
            if (doctor.getDepartmentId() > 0) {
                pstmt.setInt(10, doctor.getDepartmentId());
            } else {
                pstmt.setNull(10, Types.INTEGER);
            }
            
            pstmt.setBoolean(11, doctor.isAvailableMonday());
            pstmt.setBoolean(12, doctor.isAvailableTuesday());
            pstmt.setBoolean(13, doctor.isAvailableWednesday());
            pstmt.setBoolean(14, doctor.isAvailableThursday());
            pstmt.setBoolean(15, doctor.isAvailableFriday());
            pstmt.setBoolean(16, doctor.isAvailableSaturday());
            pstmt.setBoolean(17, doctor.isAvailableSunday());
            pstmt.setTime(18, doctor.getShiftStartTime());
            pstmt.setTime(19, doctor.getShiftEndTime());
            pstmt.setString(20, doctor.getRoomNumber());
            pstmt.setString(21, doctor.getStatus());
            pstmt.setInt(22, doctor.getDoctorId());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    /**
     * Delete doctor (soft delete)
     */
    public boolean deleteDoctor(int doctorId) throws SQLException {
        String sql = "UPDATE doctors SET is_deleted = TRUE, updated_at = CURRENT_TIMESTAMP " +
                    "WHERE doctor_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, doctorId);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    /**
     * Get doctor count
     */
    public int getDoctorCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM doctors WHERE is_deleted = FALSE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    /**
     * Generate unique doctor code
     */
    private String generateDoctorCode() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(doctor_code, 5) AS UNSIGNED)) FROM doctors";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                int maxNum = rs.getInt(1);
                return String.format("DOC-%05d", maxNum + 1);
            }
        }
        return "DOC-00001";
    }
    
    /**
     * Map ResultSet to Doctor object
     */
    private Doctor mapResultSetToDoctor(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setDoctorId(rs.getInt("doctor_id"));
        doctor.setDoctorCode(rs.getString("doctor_code"));
        doctor.setFirstName(rs.getString("first_name"));
        doctor.setLastName(rs.getString("last_name"));
        doctor.setSpecialization(rs.getString("specialization"));
        doctor.setQualification(rs.getString("qualification"));
        doctor.setLicenseNumber(rs.getString("license_number"));
        doctor.setEmail(rs.getString("email"));
        doctor.setPhoneNumber(rs.getString("phone_number"));
        doctor.setConsultationFee(rs.getDouble("consultation_fee"));
        doctor.setYearsOfExperience(rs.getInt("years_of_experience"));
        doctor.setDepartmentId(rs.getInt("department_id"));
        doctor.setJoiningDate(rs.getDate("joining_date"));
        doctor.setAvailableMonday(rs.getBoolean("availability_monday"));
        doctor.setAvailableTuesday(rs.getBoolean("availability_tuesday"));
        doctor.setAvailableWednesday(rs.getBoolean("availability_wednesday"));
        doctor.setAvailableThursday(rs.getBoolean("availability_thursday"));
        doctor.setAvailableFriday(rs.getBoolean("availability_friday"));
        doctor.setAvailableSaturday(rs.getBoolean("availability_saturday"));
        doctor.setAvailableSunday(rs.getBoolean("availability_sunday"));
        doctor.setShiftStartTime(rs.getTime("shift_start_time"));
        doctor.setShiftEndTime(rs.getTime("shift_end_time"));
        doctor.setRoomNumber(rs.getString("room_number"));
        doctor.setStatus(rs.getString("status"));
        doctor.setCreatedAt(rs.getTimestamp("created_at"));
        doctor.setUpdatedAt(rs.getTimestamp("updated_at"));
        return doctor;
    }
}
