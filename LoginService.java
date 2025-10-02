/**
 * Service for user authentication
 */
public class LoginService {
    private UserDAO userDAO;
    private SessionManager sessionManager;
    
    public LoginService() {
        this.userDAO = new UserDAO();
        this.sessionManager = SessionManager.getInstance();
    }
    
    /**
     * Authenticate user with username and password
     */
    public boolean login(String username, String password) throws Exception {
        // Validate input
        if (username == null || username.trim().isEmpty()) {
            throw new Exception("Username is required");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new Exception("Password is required");
        }
        
        // Get user from database
        User user = userDAO.getUserByUsername(username.trim());
        if (user == null) {
            throw new Exception("Invalid username or password");
        }
        
        // Verify password
        String hashedPassword = PasswordEncoder.hashPassword(password);
        if (!user.getPassword().equals(hashedPassword)) {
            throw new Exception("Invalid username or password");
        }
        
        // Check if user is active
        if (!user.isActive()) {
            throw new Exception("User account is inactive");
        }
        
        // Update last login
        userDAO.updateLastLogin(user.getUserId());
        
        // Create session
        sessionManager.createSession(user);
        
        return true;
    }
    
    /**
     * Logout current user
     */
    public void logout() {
        sessionManager.logout();
    }
    
    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return sessionManager.isLoggedIn();
    }
    
    /**
     * Get current user
     */
    public User getCurrentUser() {
        return sessionManager.getCurrentUser();
    }
    
    /**
     * Change password
     */
    public boolean changePassword(int userId, String oldPassword, String newPassword) throws Exception {
        // Validate
        if (oldPassword == null || oldPassword.trim().isEmpty()) {
            throw new Exception("Old password is required");
        }
        if (newPassword == null || newPassword.trim().isEmpty()) {
            throw new Exception("New password is required");
        }
        if (newPassword.length() < 6) {
            throw new Exception("Password must be at least 6 characters");
        }
        
        // Get user
        User user = userDAO.getUserById(userId);
        if (user == null) {
            throw new Exception("User not found");
        }
        
        // Verify old password
        String hashedOldPassword = PasswordEncoder.hashPassword(oldPassword);
        if (!user.getPassword().equals(hashedOldPassword)) {
            throw new Exception("Old password is incorrect");
        }
        
        // Update password
        String hashedNewPassword = PasswordEncoder.hashPassword(newPassword);
        return userDAO.updatePassword(userId, hashedNewPassword);
    }
    
    /**
     * Create new user (registration)
     */
    public int registerUser(String username, String password, String email, 
                           int roleId, String fullName) throws Exception {
        // Validate
        if (username == null || username.trim().isEmpty()) {
            throw new Exception("Username is required");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new Exception("Password is required");
        }
        if (password.length() < 6) {
            throw new Exception("Password must be at least 6 characters");
        }
        
        // Check if username already exists
        User existing = userDAO.getUserByUsername(username.trim());
        if (existing != null) {
            throw new Exception("Username already exists");
        }
        
        // Create user
        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(PasswordEncoder.hashPassword(password));
        user.setEmail(email);
        user.setRoleId(roleId);
        user.setActive(true);
        
        return userDAO.addUser(user);
    }
    
    /**
     * Check if current user has specific role
     */
    public boolean hasRole(String roleName) {
        return sessionManager.hasRole(roleName);
    }
    
    /**
     * Check if current user is admin
     */
    public boolean isAdmin() {
        return hasRole("Admin") || hasRole("Administrator");
    }
    
    /**
     * Check if current user is doctor
     */
    public boolean isDoctor() {
        return hasRole("Doctor");
    }
    
    /**
     * Check if current user is receptionist
     */
    public boolean isReceptionist() {
        return hasRole("Receptionist");
    }
}
