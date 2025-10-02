import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Appointment entity
 */
public class AppointmentDAO {
    
    public int addAppointment(Appointment apt) throws SQLException {
        // Generate appointment number BEFORE try-with-resources to prevent connection closing bug
        if (apt.getAppointmentNumber() == null || apt.getAppointmentNumber().isEmpty()) {
            apt.setAppointmentNumber(generateAppointmentNumber());
        }
        
        String sql = "INSERT INTO appointments (appointment_number, patient_id, doctor_id, " +
                    "appointment_date, appointment_time, appointment_type, chief_complaint, " +
                    "status, notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, apt.getAppointmentNumber());
            pstmt.setInt(2, apt.getPatientId());
            pstmt.setInt(3, apt.getDoctorId());
            pstmt.setDate(4, apt.getAppointmentDate());
            pstmt.setTime(5, apt.getAppointmentTime());
            pstmt.setString(6, apt.getAppointmentType());
            pstmt.setString(7, ""); // apt.getChiefComplaint() - method doesn't exist
            pstmt.setString(8, apt.getStatus());
            pstmt.setString(9, apt.getNotes());
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        apt.setAppointmentId(id);
                        return id;
                    }
                }
            }
        }
        return 0;
    }
    
    public Appointment getAppointmentById(int id) throws SQLException {
        String sql = "SELECT * FROM appointments WHERE appointment_id = ? AND is_deleted = FALSE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }
        }
        return null;
    }
    
    public List<Appointment> getAppointmentsByPatient(int patientId) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE patient_id = ? AND is_deleted = FALSE " +
                    "ORDER BY appointment_date DESC, appointment_time DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, patientId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    public List<Appointment> getAppointmentsByDoctor(int doctorId) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE doctor_id = ? AND is_deleted = FALSE " +
                    "ORDER BY appointment_date DESC, appointment_time DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    public List<Appointment> getAppointmentsByDate(Date date) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE appointment_date = ? AND is_deleted = FALSE " +
                    "ORDER BY appointment_time";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, date);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    public boolean updateAppointment(Appointment apt) throws SQLException {
        String sql = "UPDATE appointments SET appointment_date = ?, appointment_time = ?, " +
                    "appointment_type = ?, chief_complaint = ?, status = ?, notes = ?, " +
                    "updated_at = CURRENT_TIMESTAMP WHERE appointment_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, apt.getAppointmentDate());
            pstmt.setTime(2, apt.getAppointmentTime());
            pstmt.setString(3, apt.getAppointmentType());
            pstmt.setString(4, ""); // apt.getChiefComplaint() - method doesn't exist
            pstmt.setString(5, apt.getStatus());
            pstmt.setString(6, apt.getNotes());
            pstmt.setInt(7, apt.getAppointmentId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean cancelAppointment(int id) throws SQLException {
        String sql = "UPDATE appointments SET status = 'Cancelled', updated_at = CURRENT_TIMESTAMP " +
                    "WHERE appointment_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private String generateAppointmentNumber() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(appointment_number, 5) AS UNSIGNED)) FROM appointments";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return String.format("APT-%06d", rs.getInt(1) + 1);
            }
        }
        return "APT-000001";
    }
    
    private Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment a = new Appointment();
        a.setAppointmentId(rs.getInt("appointment_id"));
        a.setAppointmentNumber(rs.getString("appointment_number"));
        a.setPatientId(rs.getInt("patient_id"));
        a.setDoctorId(rs.getInt("doctor_id"));
        a.setAppointmentDate(rs.getDate("appointment_date"));
        a.setAppointmentTime(rs.getTime("appointment_time"));
        a.setAppointmentType(rs.getString("appointment_type"));
        // a.setChiefComplaint(rs.getString("chief_complaint")); // method doesn't exist
        a.setStatus(rs.getString("status"));
        a.setNotes(rs.getString("notes"));
        a.setCreatedAt(rs.getTimestamp("created_at"));
        a.setUpdatedAt(rs.getTimestamp("updated_at"));
        return a;
    }
}
