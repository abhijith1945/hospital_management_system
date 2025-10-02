import java.sql.*;

/**
 * Reset admin password to admin123
 */
public class ResetAdminPassword {
    
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASSWORD = "abhi@2006";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Connected to database\n");
            
            // Hash the password admin123
            String hashedPassword = hashPassword("admin123");
            
            // Update admin user
            String updateSql = "UPDATE users SET password = ?, role = 'Admin', full_name = 'System Administrator' WHERE username = 'admin'";
            
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                pstmt.setString(1, hashedPassword);
                int rows = pstmt.executeUpdate();
                
                if (rows > 0) {
                    System.out.println("✅ Admin password reset successfully!");
                    System.out.println("\n" + "═".repeat(50));
                    System.out.println("📝 LOGIN CREDENTIALS:");
                    System.out.println("═".repeat(50));
                    System.out.println("Username: admin");
                    System.out.println("Password: admin123");
                    System.out.println("═".repeat(50));
                    System.out.println("\n🚀 You can now login to the application!");
                } else {
                    System.out.println("⚠️  Admin user not found. Creating new admin...");
                    
                    String insertSql = "INSERT INTO users (username, password, role, full_name, email, status, created_at) " +
                                      "VALUES ('admin', ?, 'Admin', 'System Administrator', 'admin@hospital.com', 'Active', NOW())";
                    
                    try (PreparedStatement ins = conn.prepareStatement(insertSql)) {
                        ins.setString(1, hashedPassword);
                        ins.executeUpdate();
                        System.out.println("✅ Admin user created!");
                        System.out.println("\n" + "═".repeat(50));
                        System.out.println("📝 LOGIN CREDENTIALS:");
                        System.out.println("═".repeat(50));
                        System.out.println("Username: admin");
                        System.out.println("Password: admin123");
                        System.out.println("═".repeat(50));
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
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
            return password;
        }
    }
}
