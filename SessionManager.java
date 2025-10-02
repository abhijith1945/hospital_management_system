import java.util.HashMap;
import java.util.Map;

/**
 * Manages user sessions
 * Singleton pattern
 */
public class SessionManager {
    private static SessionManager instance;
    private Map<Integer, UserSession> activeSessions;
    private UserSession currentSession;
    
    private SessionManager() {
        this.activeSessions = new HashMap<>();
    }
    
    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }
    
    /**
     * Create new session for user
     */
    public void createSession(User user) {
        UserSession session = new UserSession(user);
        activeSessions.put(user.getUserId(), session);
        currentSession = session;
    }
    
    /**
     * Get current session
     */
    public UserSession getCurrentSession() {
        return currentSession;
    }
    
    /**
     * Get current user
     */
    public User getCurrentUser() {
        if (currentSession != null) {
            return currentSession.getUser();
        }
        return null;
    }
    
    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return currentSession != null && currentSession.isActive();
    }
    
    /**
     * Logout current user
     */
    public void logout() {
        if (currentSession != null) {
            currentSession.setActive(false);
            activeSessions.remove(currentSession.getUser().getUserId());
            currentSession = null;
        }
    }
    
    /**
     * Check if user has role
     */
    public boolean hasRole(String roleName) {
        if (currentSession != null && currentSession.getUser() != null) {
            return currentSession.getUser().getRoleName().equalsIgnoreCase(roleName);
        }
        return false;
    }
    
    /**
     * Get session by user ID
     */
    public UserSession getSession(int userId) {
        return activeSessions.get(userId);
    }
    
    /**
     * Inner class for user session
     */
    public static class UserSession {
        private User user;
        private long loginTime;
        private long lastActivityTime;
        private boolean active;
        
        public UserSession(User user) {
            this.user = user;
            this.loginTime = System.currentTimeMillis();
            this.lastActivityTime = this.loginTime;
            this.active = true;
        }
        
        public User getUser() {
            return user;
        }
        
        public long getLoginTime() {
            return loginTime;
        }
        
        public long getLastActivityTime() {
            return lastActivityTime;
        }
        
        public void updateActivity() {
            this.lastActivityTime = System.currentTimeMillis();
        }
        
        public boolean isActive() {
            return active;
        }
        
        public void setActive(boolean active) {
            this.active = active;
        }
        
        public long getSessionDuration() {
            return System.currentTimeMillis() - loginTime;
        }
        
        public boolean isTimedOut(long timeoutMillis) {
            return (System.currentTimeMillis() - lastActivityTime) > timeoutMillis;
        }
    }
}
