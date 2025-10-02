import java.sql.*;

/**
 * Complete users table fix - add all missing columns
 */
public class CompleteUsersTableFix {
    
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASSWORD = "abhi@2006";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            conn.setAutoCommit(false);
            System.out.println("✅ Connected to database\n");
            
            System.out.println("🔧 FIXING USERS TABLE - Adding all missing columns");
            System.out.println("═".repeat(60) + "\n");
            
            // Add ALL missing columns that UserDAO expects
            addColumnIfNotExists(conn, "users", "password", "VARCHAR(255) NOT NULL");
            addColumnIfNotExists(conn, "users", "role", "VARCHAR(50) DEFAULT 'Staff'");
            addColumnIfNotExists(conn, "users", "full_name", "VARCHAR(100)");
            addColumnIfNotExists(conn, "users", "email", "VARCHAR(100)");
            addColumnIfNotExists(conn, "users", "phone", "VARCHAR(15)");
            addColumnIfNotExists(conn, "users", "created_at", "TIMESTAMP DEFAULT CURRENT_TIMESTAMP");
            
            System.out.println("\n✅ Users table structure fixed!\n");
            
            conn.commit();
            
            // Now create/update admin user
            System.out.println("👤 Setting up admin user...");
            String hashedPassword = hashPassword("admin123");
            
            // Check if admin exists
            String checkSql = "SELECT COUNT(*) FROM users WHERE username = 'admin'";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(checkSql)) {
                
                if (rs.next() && rs.getInt(1) > 0) {
                    // Update existing admin
                    String updateSql = "UPDATE users SET password = ?, role = 'Admin', " +
                                      "full_name = 'System Administrator', " +
                                      "email = 'admin@hospital.com', " +
                                      "status = 'Active' " +
                                      "WHERE username = 'admin'";
                    try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                        pstmt.setString(1, hashedPassword);
                        pstmt.executeUpdate();
                        System.out.println("✅ Existing admin user updated");
                    }
                } else {
                    // Insert new admin
                    String insertSql = "INSERT INTO users (username, password, role, full_name, email, status, created_at) " +
                                      "VALUES ('admin', ?, 'Admin', 'System Administrator', 'admin@hospital.com', 'Active', NOW())";
                    try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                        pstmt.setString(1, hashedPassword);
                        pstmt.executeUpdate();
                        System.out.println("✅ New admin user created");
                    }
                }
            }
            
            conn.commit();
            
            // Show all users
            System.out.println("\n📋 CURRENT USERS IN DATABASE:");
            System.out.println("═".repeat(60));
            String listSql = "SELECT user_id, username, role, full_name, status FROM users";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(listSql)) {
                
                while (rs.next()) {
                    System.out.printf("ID: %d | %-15s | %-12s | %-20s | %s\n",
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("role") != null ? rs.getString("role") : "N/A",
                        rs.getString("full_name") != null ? rs.getString("full_name") : "N/A",
                        rs.getString("status"));
                }
            }
            
            System.out.println("═".repeat(60));
            System.out.println("\n✅ ALL DONE!\n");
            System.out.println("📝 LOGIN CREDENTIALS:");
            System.out.println("═".repeat(60));
            System.out.println("  Username: admin");
            System.out.println("  Password: admin123");
            System.out.println("═".repeat(60));
            System.out.println("\n🚀 Run the application now!");
            System.out.println("   java -cp \".;mysql-connector-j-8.0.33.jar\" HospitalGUI\n");
            
        } catch (SQLException e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void addColumnIfNotExists(Connection conn, String table, String column, String definition) {
        try {
            String sql = "ALTER TABLE " + table + " ADD COLUMN " + column + " " + definition;
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("  ✓ Added: " + table + "." + column);
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate column")) {
                System.out.println("  ✓ Exists: " + table + "." + column);
            } else {
                System.out.println("  ✗ Error adding " + table + "." + column + ": " + e.getMessage());
            }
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
