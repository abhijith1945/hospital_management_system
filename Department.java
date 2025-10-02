import java.sql.Timestamp;

public class Department {
    private int departmentId;
    private String departmentCode;
    private String departmentName;
    private String description;
    private Integer headDoctorId;
    private String location;
    private String phoneNumber;
    private String email;
    private String floorNumber;  // Added for database schema
    private String contactNumber; // Added for database schema
    private String extension;     // Added for database schema
    private String status;        // Added for database schema
    private boolean isActive;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // Constructors
    public Department() {
        this.isActive = true;
    }
    
    public Department(int departmentId, String departmentCode, String departmentName, 
                     String description, Integer headDoctorId, String location, 
                     String phoneNumber, String email) {
        this.departmentId = departmentId;
        this.departmentCode = departmentCode;
        this.departmentName = departmentName;
        this.description = description;
        this.headDoctorId = headDoctorId;
        this.location = location;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.isActive = true;
    }
    
    // Getters and Setters
    public int getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getDepartmentCode() {
        return departmentCode;
    }
    
    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getHeadDoctorId() {
        return headDoctorId;
    }
    
    public void setHeadDoctorId(Integer headDoctorId) {
        this.headDoctorId = headDoctorId;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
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
    
    // Additional setters for database schema fields
    public String getFloorNumber() {
        return floorNumber;
    }
    
    public void setFloorNumber(String floorNumber) {
        this.floorNumber = floorNumber;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    public String getExtension() {
        return extension;
    }
    
    public void setExtension(String extension) {
        this.extension = extension;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return departmentName + " (" + departmentCode + ")";
    }
}
