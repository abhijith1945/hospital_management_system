import java.sql.Timestamp;

/**
 * Role entity representing user roles in the system
 * Implements role-based access control (RBAC)
 */
public class Role {
    private int roleId;
    private String roleName;
    private String description;
    private Timestamp createdAt;
    
    // Role constants
    public static final String ADMIN = "Admin";
    public static final String DOCTOR = "Doctor";
    public static final String RECEPTIONIST = "Receptionist";
    public static final String PHARMACIST = "Pharmacist";
    public static final String NURSE = "Nurse";
    public static final String LAB_TECHNICIAN = "Lab Technician";
    
    public Role() {}
    
    public Role(int roleId, String roleName) {
        this.roleId = roleId;
        this.roleName = roleName;
    }
    
    public Role(String roleName, String description) {
        this.roleName = roleName;
        this.description = description;
    }
    
    // Getters and Setters
    public int getRoleId() { return roleId; }
    public void setRoleId(int roleId) { this.roleId = roleId; }
    
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    @Override
    public String toString() {
        return roleName;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Role role = (Role) obj;
        return roleId == role.roleId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(roleId);
    }
}