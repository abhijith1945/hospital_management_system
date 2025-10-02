import java.sql.Date;
import java.sql.Time;
import java.util.Calendar;

/**
 * Service layer for Appointment operations
 */
public class AppointmentService {
    private AppointmentDAO appointmentDAO;
    private PatientDAO patientDAO;
    
    public AppointmentService() {
        this.appointmentDAO = new AppointmentDAO();
        this.patientDAO = new PatientDAO();
    }
    
    /**
     * Book a new appointment with validation
     */
    public int bookAppointment(Appointment appointment) throws Exception {
        // Validate required fields
        if (appointment.getPatientId() == 0) {
            throw new Exception("Patient is required");
        }
        if (appointment.getDoctorId() == 0) {
            throw new Exception("Doctor is required");
        }
        if (appointment.getAppointmentDate() == null) {
            throw new Exception("Appointment date is required");
        }
        if (appointment.getAppointmentTime() == null) {
            throw new Exception("Appointment time is required");
        }
        
        // Validate patient exists
        Patient patient = patientDAO.getPatientById(appointment.getPatientId());
        if (patient == null) {
            throw new Exception("Patient not found");
        }
        
        // Validate appointment is not in the past
        Date today = new Date(System.currentTimeMillis());
        if (appointment.getAppointmentDate().before(today)) {
            throw new Exception("Cannot book appointment in the past");
        }
        
        // Set default status
        if (appointment.getStatus() == null || appointment.getStatus().isEmpty()) {
            appointment.setStatus(Appointment.STATUS_SCHEDULED);
        }
        
        // Set default type
        if (appointment.getAppointmentType() == null || appointment.getAppointmentType().isEmpty()) {
            appointment.setAppointmentType(Appointment.TYPE_NEW_VISIT);
        }
        
        return appointmentDAO.addAppointment(appointment);
    }
    
    /**
     * Get appointments for a specific date
     */
    public java.util.List<Appointment> getAppointmentsByDate(Date date) throws Exception {
        if (date == null) {
            throw new Exception("Date is required");
        }
        return appointmentDAO.getAppointmentsByDate(date);
    }
    
    /**
     * Get patient's appointments
     */
    public java.util.List<Appointment> getPatientAppointments(int patientId) throws Exception {
        return appointmentDAO.getAppointmentsByPatient(patientId);
    }
    
    /**
     * Get doctor's appointments
     */
    public java.util.List<Appointment> getDoctorAppointments(int doctorId) throws Exception {
        return appointmentDAO.getAppointmentsByDoctor(doctorId);
    }
    
    /**
     * Get today's appointments
     */
    public java.util.List<Appointment> getTodayAppointments() throws Exception {
        Date today = new Date(System.currentTimeMillis());
        return appointmentDAO.getAppointmentsByDate(today);
    }
    
    /**
     * Update appointment
     */
    public boolean updateAppointment(Appointment appointment) throws Exception {
        if (appointment.getAppointmentId() == 0) {
            throw new Exception("Appointment ID is required");
        }
        
        Appointment existing = appointmentDAO.getAppointmentById(appointment.getAppointmentId());
        if (existing == null) {
            throw new Exception("Appointment not found");
        }
        
        return appointmentDAO.updateAppointment(appointment);
    }
    
    /**
     * Cancel appointment
     */
    public boolean cancelAppointment(int appointmentId) throws Exception {
        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        if (appointment == null) {
            throw new Exception("Appointment not found");
        }
        
        if (appointment.getStatus().equals(Appointment.STATUS_COMPLETED)) {
            throw new Exception("Cannot cancel completed appointment");
        }
        
        if (appointment.getStatus().equals(Appointment.STATUS_CANCELLED)) {
            throw new Exception("Appointment already cancelled");
        }
        
        return appointmentDAO.cancelAppointment(appointmentId);
    }
    
    /**
     * Complete appointment
     */
    public boolean completeAppointment(int appointmentId) throws Exception {
        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        if (appointment == null) {
            throw new Exception("Appointment not found");
        }
        
        appointment.setStatus(Appointment.STATUS_COMPLETED);
        return appointmentDAO.updateAppointment(appointment);
    }
}
