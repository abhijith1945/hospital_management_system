/**
 * Service layer for Patient operations
 * Contains business logic and validation
 */
public class PatientService {
    private PatientDAO patientDAO;
    
    public PatientService() {
        this.patientDAO = new PatientDAO();
    }
    
    /**
     * Register a new patient with validation
     */
    public int registerPatient(Patient patient) throws Exception {
        // Validate required fields
        if (patient.getFirstName() == null || patient.getFirstName().trim().isEmpty()) {
            throw new Exception("First name is required");
        }
        if (patient.getLastName() == null || patient.getLastName().trim().isEmpty()) {
            throw new Exception("Last name is required");
        }
        if (patient.getPhoneNumber() == null || patient.getPhoneNumber().trim().isEmpty()) {
            throw new Exception("Phone number is required");
        }
        
        // Validate phone number format
        if (!isValidPhoneNumber(patient.getPhoneNumber())) {
            throw new Exception("Invalid phone number format");
        }
        
        // Validate email if provided
        if (patient.getEmail() != null && !patient.getEmail().isEmpty()) {
            if (!isValidEmail(patient.getEmail())) {
                throw new Exception("Invalid email format");
            }
        }
        
        // Add patient
        return patientDAO.addPatient(patient);
    }
    
    /**
     * Update patient information
     */
    public boolean updatePatient(Patient patient) throws Exception {
        if (patient.getPatientId() == 0) {
            throw new Exception("Patient ID is required");
        }
        
        // Check if patient exists
        Patient existing = patientDAO.getPatientById(patient.getPatientId());
        if (existing == null) {
            throw new Exception("Patient not found");
        }
        
        return patientDAO.updatePatient(patient);
    }
    
    /**
     * Search patients by keyword
     */
    public java.util.List<Patient> searchPatients(String keyword) throws Exception {
        if (keyword == null || keyword.trim().isEmpty()) {
            return patientDAO.getAllPatients();
        }
        return patientDAO.searchPatients(keyword.trim());
    }
    
    /**
     * Get patient by ID
     */
    public Patient getPatientById(int patientId) throws Exception {
        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            throw new Exception("Patient not found with ID: " + patientId);
        }
        return patient;
    }
    
    /**
     * Get all patients
     */
    public java.util.List<Patient> getAllPatients() throws Exception {
        return patientDAO.getAllPatients();
    }
    
    /**
     * Delete patient (soft delete)
     */
    public boolean deletePatient(int patientId) throws Exception {
        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            throw new Exception("Patient not found");
        }
        return patientDAO.deletePatient(patientId);
    }
    
    /**
     * Get patient statistics
     */
    public int getTotalPatientCount() throws Exception {
        return patientDAO.getPatientCount();
    }
    
    // Validation helper methods
    private boolean isValidPhoneNumber(String phone) {
        return phone.matches("\\d{10}");
    }
    
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
