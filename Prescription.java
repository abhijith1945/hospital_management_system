import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Prescription {
    private int prescriptionId;
    private String prescriptionNumber;
    private int patientId;
    private int doctorId;
    private int appointmentId;
    private Date prescriptionDate;
    private String diagnosis;
    private String instructions;
    private String followUpDate;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // For display purposes
    private String patientName;
    private String doctorName;
    
    // Prescription items (medicines)
    private List<PrescriptionMedicine> medicines;
    
    // Constructors
    public Prescription() {
        this.medicines = new ArrayList<>();
    }
    
    public Prescription(int prescriptionId, String prescriptionNumber, int patientId,
                       int doctorId, int appointmentId, Date prescriptionDate,
                       String diagnosis, String instructions, String followUpDate) {
        this.prescriptionId = prescriptionId;
        this.prescriptionNumber = prescriptionNumber;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentId = appointmentId;
        this.prescriptionDate = prescriptionDate;
        this.diagnosis = diagnosis;
        this.instructions = instructions;
        this.followUpDate = followUpDate;
        this.medicines = new ArrayList<>();
    }
    
    // Business methods
    public void addMedicine(PrescriptionMedicine medicine) {
        if (medicines == null) {
            medicines = new ArrayList<>();
        }
        medicines.add(medicine);
    }
    
    public void removeMedicine(PrescriptionMedicine medicine) {
        if (medicines != null) {
            medicines.remove(medicine);
        }
    }
    
    public int getMedicineCount() {
        return medicines != null ? medicines.size() : 0;
    }
    
    public boolean hasFollowUp() {
        return followUpDate != null && !followUpDate.trim().isEmpty();
    }
    
    // Getters and Setters
    public int getPrescriptionId() {
        return prescriptionId;
    }
    
    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }
    
    public String getPrescriptionNumber() {
        return prescriptionNumber;
    }
    
    public void setPrescriptionNumber(String prescriptionNumber) {
        this.prescriptionNumber = prescriptionNumber;
    }
    
    public int getPatientId() {
        return patientId;
    }
    
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }
    
    public int getDoctorId() {
        return doctorId;
    }
    
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }
    
    public int getAppointmentId() {
        return appointmentId;
    }
    
    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }
    
    public Date getPrescriptionDate() {
        return prescriptionDate;
    }
    
    public void setPrescriptionDate(Date prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }
    
    public String getDiagnosis() {
        return diagnosis;
    }
    
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    
    public String getInstructions() {
        return instructions;
    }
    
    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
    
    public String getFollowUpDate() {
        return followUpDate;
    }
    
    public void setFollowUpDate(String followUpDate) {
        this.followUpDate = followUpDate;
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
    
    public String getPatientName() {
        return patientName;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public String getDoctorName() {
        return doctorName;
    }
    
    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }
    
    public List<PrescriptionMedicine> getMedicines() {
        return medicines;
    }
    
    public void setMedicines(List<PrescriptionMedicine> medicines) {
        this.medicines = medicines;
    }
    
    @Override
    public String toString() {
        return prescriptionNumber + " - " + patientName + " (" + prescriptionDate + ")";
    }
}
