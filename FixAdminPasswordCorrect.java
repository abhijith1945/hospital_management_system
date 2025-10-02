import java.sql.*;
import java.security.MessageDigest;
import java.util.Base64;

/**
 * Fix admin password using CORRECT encoding (Base64, not hex)
 */
public class FixAdminPasswordCorrect {
    
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASSWORD = "abhi@2006";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Connected to database\n");
            
            // Hash password using Base64 (matching PasswordEncoder.java)
            String password = "admin123";
            String hashedPassword = hashPasswordBase64(password);
            
            System.out.println("🔐 Password Details:");
            System.out.println("   Plain text: " + password);
            System.out.println("   Hashed (Base64): " + hashedPassword);
            System.out.println();
            
            // Update admin password
            String updateSql = "UPDATE users SET password = ? WHERE username = 'admin'";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                pstmt.setString(1, hashedPassword);
                int rows = pstmt.executeUpdate();
                
                if (rows > 0) {
                    System.out.println("✅ Admin password updated successfully!");
                    System.out.println();
                    System.out.println("═".repeat(55));
                    System.out.println("📝 CORRECT LOGIN CREDENTIALS:");
                    System.out.println("═".repeat(55));
                    System.out.println("  Username: admin");
                    System.out.println("  Password: admin123");
                    System.out.println("═".repeat(55));
                    System.out.println();
                    System.out.println("🚀 Login should now work!");
                    System.out.println("   If the app is already running, close it and restart:");
                    System.out.println("   java -cp \".;mysql-connector-j-8.0.33.jar\" HospitalGUI");
                } else {
                    System.out.println("⚠️  No admin user found!");
                }
            }
            
            // Verify by reading back
            System.out.println("\n🔍 Verification:");
            String verifySql = "SELECT username, password, role FROM users WHERE username = 'admin'";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(verifySql)) {
                
                if (rs.next()) {
                    String storedPassword = rs.getString("password");
                    System.out.println("   Stored hash: " + storedPassword);
                    System.out.println("   Match: " + storedPassword.equals(hashedPassword));
                    System.out.println("   Role: " + rs.getString("role"));
                }
            }
            
        } catch (Exception e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Hash password using SHA-256 with Base64 encoding (matches PasswordEncoder.java)
     */
    private static String hashPasswordBase64(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}
