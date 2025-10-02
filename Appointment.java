import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

public class Appointment {
    private int appointmentId;
    private String appointmentNumber;
    private int patientId;
    private int doctorId;
    private Date appointmentDate;
    private Time appointmentTime;
    private String appointmentType; // New Visit, Follow-up, Emergency, Consultation, etc.
    private String status; // Scheduled, Confirmed, Completed, Cancelled, No-Show
    private String reason;
    private String notes;
    private Integer billId;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // For display purposes
    private String patientName;
    private String doctorName;
    private String departmentName;
    
    // Appointment Types Constants
    public static final String TYPE_NEW_VISIT = "New Visit";
    public static final String TYPE_FOLLOW_UP = "Follow-up";
    public static final String TYPE_EMERGENCY = "Emergency";
    public static final String TYPE_CONSULTATION = "Consultation";
    public static final String TYPE_CHECKUP = "Check-up";
    
    // Status Constants
    public static final String STATUS_SCHEDULED = "Scheduled";
    public static final String STATUS_CONFIRMED = "Confirmed";
    public static final String STATUS_COMPLETED = "Completed";
    public static final String STATUS_CANCELLED = "Cancelled";
    public static final String STATUS_NO_SHOW = "No-Show";
    
    // Constructors
    public Appointment() {
        this.status = STATUS_SCHEDULED;
    }
    
    public Appointment(int appointmentId, String appointmentNumber, int patientId, 
                      int doctorId, Date appointmentDate, Time appointmentTime,
                      String appointmentType, String status, String reason, String notes) {
        this.appointmentId = appointmentId;
        this.appointmentNumber = appointmentNumber;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.appointmentType = appointmentType;
        this.status = status;
        this.reason = reason;
        this.notes = notes;
    }
    
    // Business methods
    public boolean isPast() {
        if (appointmentDate == null) return false;
        return appointmentDate.before(new Date(System.currentTimeMillis()));
    }
    
    public boolean isToday() {
        if (appointmentDate == null) return false;
        Date today = new Date(System.currentTimeMillis());
        return appointmentDate.toString().equals(today.toString());
    }
    
    public boolean canCancel() {
        return STATUS_SCHEDULED.equals(status) || STATUS_CONFIRMED.equals(status);
    }
    
    public String getAppointmentDateTime() {
        return appointmentDate + " " + appointmentTime;
    }
    
    // Getters and Setters
    public int getAppointmentId() {
        return appointmentId;
    }
    
    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }
    
    public String getAppointmentNumber() {
        return appointmentNumber;
    }
    
    public void setAppointmentNumber(String appointmentNumber) {
        this.appointmentNumber = appointmentNumber;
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
    
    public Date getAppointmentDate() {
        return appointmentDate;
    }
    
    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    
    public Time getAppointmentTime() {
        return appointmentTime;
    }
    
    public void setAppointmentTime(Time appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
    
    public String getAppointmentType() {
        return appointmentType;
    }
    
    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public Integer getBillId() {
        return billId;
    }
    
    public void setBillId(Integer billId) {
        this.billId = billId;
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
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    @Override
    public String toString() {
        return appointmentNumber + " - " + patientName + " with " + doctorName;
    }
}
