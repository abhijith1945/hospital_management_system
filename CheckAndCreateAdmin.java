import java.sql.*;

/**
 * Check users table and create default admin if needed
 */
public class CheckAndCreateAdmin {
    
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASSWORD = "abhi@2006";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Connected to database\n");
            
            // Check existing users
            System.out.println("📋 EXISTING USERS IN DATABASE:");
            System.out.println("═══════════════════════════════════════════════════");
            String query = "SELECT user_id, username, role, full_name, status FROM users";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {
                
                int count = 0;
                while (rs.next()) {
                    count++;
                    System.out.printf("ID: %d | Username: %s | Role: %s | Name: %s | Status: %s\n",
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("role"),
                        rs.getString("full_name"),
                        rs.getString("status"));
                }
                
                if (count == 0) {
                    System.out.println("⚠️  No users found! Creating default admin...\n");
                    createDefaultAdmin(conn);
                } else {
                    System.out.println("\n✅ Total users: " + count);
                    System.out.println("\n📝 LOGIN CREDENTIALS:");
                    System.out.println("═══════════════════════════════════════════════════");
                    System.out.println("Username: admin");
                    System.out.println("Password: admin123");
                    System.out.println("═══════════════════════════════════════════════════");
                }
            }
            
        } catch (SQLException e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void createDefaultAdmin(Connection conn) throws SQLException {
        // First, check if admin already exists
        String checkSql = "SELECT COUNT(*) FROM users WHERE username = 'admin'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkSql)) {
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("✅ Admin user already exists!");
                return;
            }
        }
        
        // Create admin user with hashed password
        // Password: admin123 (hashed using PasswordEncoder logic)
        String hashedPassword = hashPassword("admin123");
        
        String insertSql = "INSERT INTO users (username, password, role, full_name, email, status, created_at) " +
                          "VALUES ('admin', ?, 'Admin', 'System Administrator', 'admin@hospital.com', 'Active', NOW())";
        
        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
            pstmt.setString(1, hashedPassword);
            int rows = pstmt.executeUpdate();
            
            if (rows > 0) {
                System.out.println("✅ Default admin user created successfully!");
                System.out.println("\n📝 LOGIN CREDENTIALS:");
                System.out.println("═══════════════════════════════════════════════════");
                System.out.println("Username: admin");
                System.out.println("Password: admin123");
                System.out.println("═══════════════════════════════════════════════════");
                System.out.println("\n🚀 You can now login to the application!");
            }
        }
    }
    
    // Simple password hashing (matches PasswordEncoder.java logic)
    private static String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            return password; // Fallback to plain text if hashing fails
        }
    }
}
