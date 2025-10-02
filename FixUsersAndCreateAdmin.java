import java.sql.*;

/**
 * Fix users table and check/create admin
 */
public class FixUsersAndCreateAdmin {
    
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASSWORD = "abhi@2006";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            conn.setAutoCommit(false);
            System.out.println("✅ Connected to database\n");
            
            // Add missing columns to users table
            System.out.println("[1/2] Fixing users table schema...");
            addColumnIfNotExists(conn, "users", "role", "VARCHAR(50) DEFAULT 'Staff'");
            addColumnIfNotExists(conn, "users", "full_name", "VARCHAR(100)");
            addColumnIfNotExists(conn, "users", "email", "VARCHAR(100)");
            addColumnIfNotExists(conn, "users", "phone", "VARCHAR(15)");
            addColumnIfNotExists(conn, "users", "created_at", "TIMESTAMP DEFAULT CURRENT_TIMESTAMP");
            System.out.println("  ✓ Users table schema fixed\n");
            
            conn.commit();
            
            // Check existing users
            System.out.println("[2/2] Checking users...");
            String query = "SELECT user_id, username, role, full_name, status FROM users";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {
                
                int count = 0;
                System.out.println("\n📋 EXISTING USERS:");
                System.out.println("═══════════════════════════════════════════════════");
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
                    System.out.println("⚠️  No users found!\n");
                    createDefaultUsers(conn);
                } else {
                    System.out.println("═══════════════════════════════════════════════════");
                    System.out.println("✅ Total users: " + count);
                    
                    // Update existing users with default role if null
                    try (Statement upd = conn.createStatement()) {
                        upd.execute("UPDATE users SET role = 'Admin' WHERE role IS NULL AND username = 'admin'");
                        upd.execute("UPDATE users SET role = 'Staff' WHERE role IS NULL");
                        upd.execute("UPDATE users SET full_name = username WHERE full_name IS NULL");
                        conn.commit();
                        System.out.println("✓ Existing users updated with roles\n");
                    }
                    
                    showLoginInfo();
                }
            }
            
        } catch (SQLException e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void addColumnIfNotExists(Connection conn, String table, String column, String definition) throws SQLException {
        try {
            String sql = "ALTER TABLE " + table + " ADD COLUMN " + column + " " + definition;
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("  ✓ " + table + "." + column + " added");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate column")) {
                System.out.println("  ✓ " + table + "." + column + " exists");
            } else {
                throw e;
            }
        }
    }
    
    private static void createDefaultUsers(Connection conn) throws SQLException {
        System.out.println("Creating default users...\n");
        
        // Create admin user
        String hashedAdminPass = hashPassword("admin123");
        String adminSql = "INSERT INTO users (username, password, role, full_name, email, status, created_at) " +
                         "VALUES ('admin', ?, 'Admin', 'System Administrator', 'admin@hospital.com', 'Active', NOW())";
        
        try (PreparedStatement pstmt = conn.prepareStatement(adminSql)) {
            pstmt.setString(1, hashedAdminPass);
            pstmt.executeUpdate();
            System.out.println("✅ Admin user created");
        }
        
        // Create doctor user
        String hashedDoctorPass = hashPassword("doctor123");
        String doctorSql = "INSERT INTO users (username, password, role, full_name, email, status, created_at) " +
                          "VALUES ('doctor', ?, 'Doctor', 'Dr. John Smith', 'doctor@hospital.com', 'Active', NOW())";
        
        try (PreparedStatement pstmt = conn.prepareStatement(doctorSql)) {
            pstmt.setString(1, hashedDoctorPass);
            pstmt.executeUpdate();
            System.out.println("✅ Doctor user created");
        }
        
        // Create receptionist user
        String hashedReceptionistPass = hashPassword("reception123");
        String receptionSql = "INSERT INTO users (username, password, role, full_name, email, status, created_at) " +
                             "VALUES ('reception', ?, 'Receptionist', 'Mary Johnson', 'reception@hospital.com', 'Active', NOW())";
        
        try (PreparedStatement pstmt = conn.prepareStatement(receptionSql)) {
            pstmt.setString(1, hashedReceptionistPass);
            pstmt.executeUpdate();
            System.out.println("✅ Receptionist user created");
        }
        
        conn.commit();
        
        System.out.println("\n" + "═".repeat(55));
        System.out.println("✅ DEFAULT USERS CREATED SUCCESSFULLY!");
        System.out.println("═".repeat(55));
        showLoginInfo();
    }
    
    private static void showLoginInfo() {
        System.out.println("\n📝 LOGIN CREDENTIALS:");
        System.out.println("═".repeat(55));
        System.out.println("1️⃣  ADMIN:");
        System.out.println("   Username: admin");
        System.out.println("   Password: admin123");
        System.out.println();
        System.out.println("2️⃣  DOCTOR:");
        System.out.println("   Username: doctor");
        System.out.println("   Password: doctor123");
        System.out.println();
        System.out.println("3️⃣  RECEPTIONIST:");
        System.out.println("   Username: reception");
        System.out.println("   Password: reception123");
        System.out.println("═".repeat(55));
        System.out.println("\n🚀 You can now login to the Hospital Management System!");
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
