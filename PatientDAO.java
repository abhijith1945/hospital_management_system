import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Patient entity
 * Handles all database operations for patients
 */
public class PatientDAO {
    
    /**
     * Add a new patient to the database
     * @param patient Patient object to insert
     * @return Generated patient ID, or -1 if failed
     */
    public int addPatient(Patient patient) {
        // Generate patient code BEFORE opening connection to avoid closing shared connection
        if (patient.getPatientCode() == null || patient.getPatientCode().isEmpty()) {
            patient.setPatientCode(generatePatientCode());
        }
        
        // Match actual database columns: patient_code, first_name, last_name, date_of_birth,
        // gender, phone, email, address, blood_group, emergency_contact, 
        // insurance_provider, insurance_policy_number, allergies, is_active
        String sql = "INSERT INTO patients (patient_code, first_name, last_name, date_of_birth, " +
                    "gender, phone, email, address, blood_group, emergency_contact, " +
                    "insurance_provider, insurance_policy_number, allergies, is_active) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            // Combine address fields if needed
            String fullAddress = patient.getAddress();
            if (patient.getCity() != null && !patient.getCity().isEmpty()) {
                fullAddress += ", " + patient.getCity();
            }
            if (patient.getState() != null && !patient.getState().isEmpty()) {
                fullAddress += ", " + patient.getState();
            }
            if (patient.getZipCode() != null && !patient.getZipCode().isEmpty()) {
                fullAddress += " " + patient.getZipCode();
            }
            
            // Combine emergency contact fields
            String emergencyContact = "";
            if (patient.getEmergencyContactName() != null) {
                emergencyContact = patient.getEmergencyContactName();
                if (patient.getEmergencyContactPhone() != null) {
                    emergencyContact += " - " + patient.getEmergencyContactPhone();
                }
                if (patient.getEmergencyContactRelation() != null) {
                    emergencyContact += " (" + patient.getEmergencyContactRelation() + ")";
                }
            }
            
            pstmt.setString(1, patient.getPatientCode());
            pstmt.setString(2, patient.getFirstName());
            pstmt.setString(3, patient.getLastName());
            pstmt.setDate(4, patient.getDateOfBirth());
            pstmt.setString(5, patient.getGender());
            pstmt.setString(6, patient.getPhoneNumber()); // maps to 'phone' column
            pstmt.setString(7, patient.getEmail());
            pstmt.setString(8, fullAddress);
            pstmt.setString(9, patient.getBloodGroup());
            pstmt.setString(10, emergencyContact);
            pstmt.setString(11, patient.getInsuranceProvider());
            pstmt.setString(12, patient.getInsuranceNumber()); // maps to 'insurance_policy_number'
            pstmt.setString(13, patient.getAllergies());
            pstmt.setBoolean(14, patient.isActive()); // IMPORTANT: Set is_active to true
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    int patientId = rs.getInt(1);
                    patient.setPatientId(patientId);
                    System.out.println("✓ Patient added successfully: " + patient.getFullName() + 
                                     " (" + patient.getPatientCode() + ")");
                    return patientId;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding patient: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }
    
    /**
     * Retrieve patient by ID
     * @param patientId Patient ID
     * @return Patient object or null if not found
     */
    public Patient getPatientById(int patientId) {
        String sql = "SELECT * FROM patients WHERE patient_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPatient(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving patient: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Retrieve patient by patient code
     * @param patientCode Patient code
     * @return Patient object or null if not found
     */
    public Patient getPatientByCode(String patientCode) {
        String sql = "SELECT * FROM patients WHERE patient_code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, patientCode);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPatient(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving patient: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Get all patients
     * @return List of all patients
     */
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE is_active = TRUE ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                patients.add(mapResultSetToPatient(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving patients: " + e.getMessage());
            e.printStackTrace();
        }
        return patients;
    }
    
    /**
     * Search patients by name or code
     * @param searchTerm Search term
     * @return List of matching patients
     */
    public List<Patient> searchPatients(String searchTerm) {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE is_active = TRUE AND " +
                    "(first_name LIKE ? OR last_name LIKE ? OR patient_code LIKE ? OR phone LIKE ?) " +
                    "ORDER BY first_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + searchTerm + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                patients.add(mapResultSetToPatient(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching patients: " + e.getMessage());
            e.printStackTrace();
        }
        return patients;
    }
    
    /**
     * Update patient information
     * @param patient Patient object with updated information
     * @return true if update successful
     */
    public boolean updatePatient(Patient patient) {
        // Match actual database columns
        String sql = "UPDATE patients SET first_name = ?, last_name = ?, date_of_birth = ?, " +
                    "gender = ?, blood_group = ?, phone = ?, email = ?, address = ?, " +
                    "emergency_contact = ?, insurance_provider = ?, insurance_policy_number = ?, " +
                    "allergies = ?, is_active = ?, updated_at = CURRENT_TIMESTAMP WHERE patient_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Combine address fields if needed
            String fullAddress = patient.getAddress();
            if (patient.getCity() != null && !patient.getCity().isEmpty()) {
                fullAddress += ", " + patient.getCity();
            }
            if (patient.getState() != null && !patient.getState().isEmpty()) {
                fullAddress += ", " + patient.getState();
            }
            if (patient.getZipCode() != null && !patient.getZipCode().isEmpty()) {
                fullAddress += " " + patient.getZipCode();
            }
            
            // Combine emergency contact fields
            String emergencyContact = "";
            if (patient.getEmergencyContactName() != null) {
                emergencyContact = patient.getEmergencyContactName();
                if (patient.getEmergencyContactPhone() != null) {
                    emergencyContact += " - " + patient.getEmergencyContactPhone();
                }
                if (patient.getEmergencyContactRelation() != null) {
                    emergencyContact += " (" + patient.getEmergencyContactRelation() + ")";
                }
            }
            
            pstmt.setString(1, patient.getFirstName());
            pstmt.setString(2, patient.getLastName());
            pstmt.setDate(3, patient.getDateOfBirth());
            pstmt.setString(4, patient.getGender());
            pstmt.setString(5, patient.getBloodGroup());
            pstmt.setString(6, patient.getPhoneNumber()); // maps to 'phone'
            pstmt.setString(7, patient.getEmail());
            pstmt.setString(8, fullAddress);
            pstmt.setString(9, emergencyContact);
            pstmt.setString(10, patient.getInsuranceProvider());
            pstmt.setString(11, patient.getInsuranceNumber()); // maps to 'insurance_policy_number'
            pstmt.setString(12, patient.getAllergies());
            pstmt.setBoolean(13, patient.isActive());
            pstmt.setInt(14, patient.getPatientId());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("✓ Patient updated successfully: " + patient.getFullName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating patient: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Delete patient (soft delete - set is_active to FALSE)
     * @param patientId Patient ID
     * @return true if delete successful
     */
    public boolean deletePatient(int patientId) {
        String sql = "UPDATE patients SET is_active = FALSE, updated_at = CURRENT_TIMESTAMP WHERE patient_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, patientId);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("✓ Patient deleted successfully");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting patient: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Get patient count
     * @return Total number of active patients
     */
    public int getPatientCount() {
        String sql = "SELECT COUNT(*) FROM patients WHERE is_active = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting patient count: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }
    
    /**
     * Generate unique patient code
     * @return Generated patient code (e.g., PAT-00001)
     */
    private String generatePatientCode() {
        String sql = "SELECT COUNT(*) + 1 as next_id FROM patients";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                int nextId = rs.getInt("next_id");
                return String.format("PAT-%05d", nextId);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "PAT-00001";
    }
    
    /**
     * Map ResultSet to Patient object
     * @param rs ResultSet
     * @return Patient object
     */
    private Patient mapResultSetToPatient(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setPatientId(rs.getInt("patient_id"));
        patient.setPatientCode(rs.getString("patient_code"));
        patient.setFirstName(rs.getString("first_name"));
        patient.setLastName(rs.getString("last_name"));
        patient.setDateOfBirth(rs.getDate("date_of_birth"));
        patient.setGender(rs.getString("gender"));
        patient.setBloodGroup(rs.getString("blood_group"));
        
        // Map 'phone' column to phoneNumber field
        patient.setPhoneNumber(rs.getString("phone"));
        patient.setEmail(rs.getString("email"));
        
        // Address is stored as single field in DB
        String address = rs.getString("address");
        patient.setAddress(address);
        // We can't split it back to city/state/zip, so leave those null or parse if needed
        
        // Emergency contact is stored as single field in DB
        String emergencyContact = rs.getString("emergency_contact");
        if (emergencyContact != null && !emergencyContact.isEmpty()) {
            // Try to parse: "Name - Phone (Relation)"
            patient.setEmergencyContactName(emergencyContact); // Store full string for now
            // Could add parsing logic here if needed
        }
        
        patient.setInsuranceProvider(rs.getString("insurance_provider"));
        // Map 'insurance_policy_number' to insuranceNumber field
        patient.setInsuranceNumber(rs.getString("insurance_policy_number"));
        patient.setAllergies(rs.getString("allergies"));
        patient.setActive(rs.getBoolean("is_active"));
        patient.setCreatedAt(rs.getTimestamp("created_at"));
        patient.setUpdatedAt(rs.getTimestamp("updated_at"));
        return patient;
    }
}
