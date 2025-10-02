import java.sql.*;

public class QuickDiagnose {
    public static void main(String[] args) {
        System.out.println("=== QUICK DIAGNOSIS ===\n");
        
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", "root", "abhi@2006")) {
            
            System.out.println("✓ Database connected\n");
            
            // Check users table
            System.out.println("USERS TABLE:");
            System.out.println("-".repeat(80));
            String sql = "SELECT user_id, username, password, role, status FROM users";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                
                int count = 0;
                while (rs.next()) {
                    count++;
                    System.out.println("ID: " + rs.getInt("user_id"));
                    System.out.println("Username: " + rs.getString("username"));
                    System.out.println("Password Hash: " + rs.getString("password"));
                    System.out.println("Role: " + rs.getString("role"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("-".repeat(80));
                }
                
                if (count == 0) {
                    System.out.println("❌ NO USERS FOUND! Table is empty!");
                    System.out.println("\nCreating admin user now...\n");
                    createAdmin(conn);
                }
            }
            
            // Test password verification
            System.out.println("\nPASSWORD VERIFICATION TEST:");
            System.out.println("-".repeat(80));
            String testPassword = "admin123";
            String expectedHash = hashPassword(testPassword);
            System.out.println("Plain password: " + testPassword);
            System.out.println("Expected hash: " + expectedHash);
            
            String actualSql = "SELECT password FROM users WHERE username = 'admin'";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(actualSql)) {
                if (rs.next()) {
                    String actualHash = rs.getString("password");
                    System.out.println("Actual hash:   " + actualHash);
                    System.out.println("Match: " + expectedHash.equals(actualHash));
                    
                    if (!expectedHash.equals(actualHash)) {
                        System.out.println("\n❌ PASSWORDS DON'T MATCH! Fixing now...\n");
                        fixAdminPassword(conn);
                    } else {
                        System.out.println("\n✅ Password is correct!");
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void createAdmin(Connection conn) throws SQLException {
        String hash = hashPassword("admin123");
        String sql = "INSERT INTO users (username, password, role, full_name, status) " +
                    "VALUES ('admin', ?, 'Admin', 'System Administrator', 'Active')";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, hash);
            pstmt.executeUpdate();
            System.out.println("✅ Admin user created!");
        }
    }
    
    private static void fixAdminPassword(Connection conn) throws SQLException {
        String hash = hashPassword("admin123");
        String sql = "UPDATE users SET password = ? WHERE username = 'admin'";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, hash);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Admin password fixed! (" + rows + " row updated)");
        }
    }
    
    private static String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            return java.util.Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
