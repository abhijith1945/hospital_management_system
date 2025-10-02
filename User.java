import java.sql.Timestamp;

/**
 * User entity for authentication and authorization
 * Represents system users with role-based access
 */
public class User {
    private int userId;
    private String username;
    private String password;
    private int roleId;
    private String roleName; // Denormalized for display
    private String email;
    private boolean isActive;
    private Timestamp lastLogin;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public User() {
        this.isActive = true;
    }
    
    public User(String username, String password, int roleId) {
        this();
        this.username = username;
        this.password = password;
        this.roleId = roleId;
    }
    
    // Getters and Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public int getRoleId() { return roleId; }
    public void setRoleId(int roleId) { this.roleId = roleId; }
    
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    
    public Timestamp getLastLogin() { return lastLogin; }
    public void setLastLogin(Timestamp lastLogin) { this.lastLogin = lastLogin; }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }
    
    /**
     * Check if user has specific role
     */
    public boolean hasRole(String roleName) {
        return this.roleName != null && this.roleName.equalsIgnoreCase(roleName);
    }
    
    /**
     * Get display name for UI
     */
    public String getDisplayName() {
        return username + " (" + (roleName != null ? roleName : "Unknown") + ")";
    }
    
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", roleName='" + roleName + '\'' +
                ", email='" + email + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}