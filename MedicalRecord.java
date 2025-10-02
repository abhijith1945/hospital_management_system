import java.sql.Date;
import java.sql.Timestamp;

public class MedicalRecord {
    private int recordId;
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private Date visitDate;
    private String chiefComplaint;
    private String presentIllness;
    private String vitalSigns; // JSON or formatted string: BP=120/80, Temp=98.6, etc.
    private String physicalExamination;
    private String diagnosis;
    private String treatmentPlan;
    private String labTests;
    private String prescriptionId;
    private String followUpDate;
    private String notes;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // For display purposes
    private String patientName;
    private String doctorName;
    
    // Constructors
    public MedicalRecord() {
    }
    
    public MedicalRecord(int recordId, int appointmentId, int patientId, int doctorId,
                        Date visitDate, String chiefComplaint, String presentIllness,
                        String vitalSigns, String physicalExamination, String diagnosis,
                        String treatmentPlan, String labTests, String prescriptionId,
                        String followUpDate, String notes) {
        this.recordId = recordId;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.visitDate = visitDate;
        this.chiefComplaint = chiefComplaint;
        this.presentIllness = presentIllness;
        this.vitalSigns = vitalSigns;
        this.physicalExamination = physicalExamination;
        this.diagnosis = diagnosis;
        this.treatmentPlan = treatmentPlan;
        this.labTests = labTests;
        this.prescriptionId = prescriptionId;
        this.followUpDate = followUpDate;
        this.notes = notes;
    }
    
    // Business methods
    public boolean hasFollowUp() {
        return followUpDate != null && !followUpDate.trim().isEmpty();
    }
    
    public boolean hasPrescription() {
        return prescriptionId != null && !prescriptionId.trim().isEmpty();
    }
    
    // Helper method to parse vital signs
    public String getVitalSign(String key) {
        if (vitalSigns == null) return "";
        String[] signs = vitalSigns.split(",");
        for (String sign : signs) {
            if (sign.trim().startsWith(key + "=")) {
                return sign.trim().substring(key.length() + 1);
            }
        }
        return "";
    }
    
    // Helper method to set vital signs
    public void setVitalSign(String key, String value) {
        if (vitalSigns == null || vitalSigns.isEmpty()) {
            vitalSigns = key + "=" + value;
        } else {
            vitalSigns += ", " + key + "=" + value;
        }
    }
    
    // Getters and Setters
    public int getRecordId() {
        return recordId;
    }
    
    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }
    
    public int getAppointmentId() {
        return appointmentId;
    }
    
    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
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
    
    public Date getVisitDate() {
        return visitDate;
    }
    
    public void setVisitDate(Date visitDate) {
        this.visitDate = visitDate;
    }
    
    public String getChiefComplaint() {
        return chiefComplaint;
    }
    
    public void setChiefComplaint(String chiefComplaint) {
        this.chiefComplaint = chiefComplaint;
    }
    
    public String getPresentIllness() {
        return presentIllness;
    }
    
    public void setPresentIllness(String presentIllness) {
        this.presentIllness = presentIllness;
    }
    
    public String getVitalSigns() {
        return vitalSigns;
    }
    
    public void setVitalSigns(String vitalSigns) {
        this.vitalSigns = vitalSigns;
    }
    
    public String getPhysicalExamination() {
        return physicalExamination;
    }
    
    public void setPhysicalExamination(String physicalExamination) {
        this.physicalExamination = physicalExamination;
    }
    
    public String getDiagnosis() {
        return diagnosis;
    }
    
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    
    public String getTreatmentPlan() {
        return treatmentPlan;
    }
    
    public void setTreatmentPlan(String treatmentPlan) {
        this.treatmentPlan = treatmentPlan;
    }
    
    public String getLabTests() {
        return labTests;
    }
    
    public void setLabTests(String labTests) {
        this.labTests = labTests;
    }
    
    public String getPrescriptionId() {
        return prescriptionId;
    }
    
    public void setPrescriptionId(String prescriptionId) {
        this.prescriptionId = prescriptionId;
    }
    
    public String getFollowUpDate() {
        return followUpDate;
    }
    
    public void setFollowUpDate(String followUpDate) {
        this.followUpDate = followUpDate;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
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
    
    @Override
    public String toString() {
        return "Visit on " + visitDate + " - " + diagnosis;
    }
}
