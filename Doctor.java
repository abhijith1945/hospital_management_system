import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

public class Doctor {
    private int doctorId;
    private String doctorCode;
    private String firstName;
    private String lastName;
    private String specialization;
    private String qualification;
    private String licenseNumber;
    private int departmentId;
    private String phoneNumber;
    private String email;
    private String address;
    private Date dateOfBirth;
    private String gender;
    private int experienceYears;
    private double consultationFee;
    private Time availableFrom;
    private Time availableTo;
    private String availableDays; // e.g., "Mon,Tue,Wed,Thu,Fri"
    
    // Database schema fields
    private int yearsOfExperience;
    private Date joiningDate;
    private boolean availableMonday;
    private boolean availableTuesday;
    private boolean availableWednesday;
    private boolean availableThursday;
    private boolean availableFriday;
    private boolean availableSaturday;
    private boolean availableSunday;
    private Time shiftStartTime;
    private Time shiftEndTime;
    private String roomNumber;
    private String status;
    
    private boolean isActive;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // For display purposes
    private String departmentName;
    
    // Constructors
    public Doctor() {
        this.isActive = true;
    }
    
    public Doctor(int doctorId, String doctorCode, String firstName, String lastName,
                 String specialization, String qualification, String licenseNumber,
                 int departmentId, String phoneNumber, String email, String address,
                 Date dateOfBirth, String gender, int experienceYears, 
                 double consultationFee, Time availableFrom, Time availableTo,
                 String availableDays) {
        this.doctorId = doctorId;
        this.doctorCode = doctorCode;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.qualification = qualification;
        this.licenseNumber = licenseNumber;
        this.departmentId = departmentId;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.availableFrom = availableFrom;
        this.availableTo = availableTo;
        this.availableDays = availableDays;
        this.isActive = true;
    }
    
    // Business methods
    public String getFullName() {
        return "Dr. " + firstName + " " + lastName;
    }
    
    public int getAge() {
        if (dateOfBirth == null) return 0;
        long ageInMillis = System.currentTimeMillis() - dateOfBirth.getTime();
        return (int) (ageInMillis / (1000L * 60 * 60 * 24 * 365));
    }
    
    // Getters and Setters
    public int getDoctorId() {
        return doctorId;
    }
    
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }
    
    public String getDoctorCode() {
        return doctorCode;
    }
    
    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public String getQualification() {
        return qualification;
    }
    
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
    
    public String getLicenseNumber() {
        return licenseNumber;
    }
    
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    
    public int getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public Date getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public int getExperienceYears() {
        return experienceYears;
    }
    
    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }
    
    public double getConsultationFee() {
        return consultationFee;
    }
    
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }
    
    public Time getAvailableFrom() {
        return availableFrom;
    }
    
    public void setAvailableFrom(Time availableFrom) {
        this.availableFrom = availableFrom;
    }
    
    public Time getAvailableTo() {
        return availableTo;
    }
    
    public void setAvailableTo(Time availableTo) {
        this.availableTo = availableTo;
    }
    
    public String getAvailableDays() {
        return availableDays;
    }
    
    public void setAvailableDays(String availableDays) {
        this.availableDays = availableDays;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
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
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    // Getters and setters for database schema fields
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public Date getJoiningDate() {
        return joiningDate;
    }
    
    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }
    
    public boolean isAvailableMonday() {
        return availableMonday;
    }
    
    public void setAvailableMonday(boolean availableMonday) {
        this.availableMonday = availableMonday;
    }
    
    public boolean isAvailableTuesday() {
        return availableTuesday;
    }
    
    public void setAvailableTuesday(boolean availableTuesday) {
        this.availableTuesday = availableTuesday;
    }
    
    public boolean isAvailableWednesday() {
        return availableWednesday;
    }
    
    public void setAvailableWednesday(boolean availableWednesday) {
        this.availableWednesday = availableWednesday;
    }
    
    public boolean isAvailableThursday() {
        return availableThursday;
    }
    
    public void setAvailableThursday(boolean availableThursday) {
        this.availableThursday = availableThursday;
    }
    
    public boolean isAvailableFriday() {
        return availableFriday;
    }
    
    public void setAvailableFriday(boolean availableFriday) {
        this.availableFriday = availableFriday;
    }
    
    public boolean isAvailableSaturday() {
        return availableSaturday;
    }
    
    public void setAvailableSaturday(boolean availableSaturday) {
        this.availableSaturday = availableSaturday;
    }
    
    public boolean isAvailableSunday() {
        return availableSunday;
    }
    
    public void setAvailableSunday(boolean availableSunday) {
        this.availableSunday = availableSunday;
    }
    
    public Time getShiftStartTime() {
        return shiftStartTime;
    }
    
    public void setShiftStartTime(Time shiftStartTime) {
        this.shiftStartTime = shiftStartTime;
    }
    
    public Time getShiftEndTime() {
        return shiftEndTime;
    }
    
    public void setShiftEndTime(Time shiftEndTime) {
        this.shiftEndTime = shiftEndTime;
    }
    
    public String getRoomNumber() {
        return roomNumber;
    }
    
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return getFullName() + " - " + specialization;
    }
}
