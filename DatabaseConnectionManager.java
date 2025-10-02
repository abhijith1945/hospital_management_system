import java.sql.*;
import java.io.*;
import java.util.Properties;

/**
 * Enhanced Database Connection Manager with Auto-Setup
 * - Reads credentials from config file or uses defaults
 * - Auto-creates database if missing
 * - Auto-runs schema setup if tables missing
 * - Provides clear error messages
 */
public class DatabaseConnectionManager {
    
    // Default configuration (can be overridden by db.properties file)
    private static String DB_HOST = "localhost";
    private static String DB_PORT = "3306";
    private static String DB_NAME = "hospital";
    private static String DB_USERNAME = "root";
    private static String DB_PASSWORD = "abhi@2006"; // Change this to match your MySQL password
    private static String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private static Connection connection = null;
    private static boolean setupCompleted = false;
    
    // Load configuration from file if exists
    static {
        loadConfiguration();
    }
    
    /**
     * Load database configuration from db.properties file
     */
    private static void loadConfiguration() {
        File configFile = new File("db.properties");
        if (configFile.exists()) {
            try (FileInputStream fis = new FileInputStream(configFile)) {
                Properties props = new Properties();
                props.load(fis);
                
                DB_HOST = props.getProperty("db.host", DB_HOST);
                DB_PORT = props.getProperty("db.port", DB_PORT);
                DB_NAME = props.getProperty("db.name", DB_NAME);
                DB_USERNAME = props.getProperty("db.username", DB_USERNAME);
                DB_PASSWORD = props.getProperty("db.password", DB_PASSWORD);
                
                System.out.println("✓ Loaded database configuration from db.properties");
            } catch (IOException e) {
                System.out.println("ℹ No db.properties found, using default configuration");
            }
        }
    }
    
    /**
     * Get database connection with auto-setup
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load MySQL driver
            Class.forName(DB_DRIVER);
            
            // Try to connect to database
            if (connection == null || connection.isClosed()) {
                try {
                    String url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", 
                                              DB_HOST, DB_PORT, DB_NAME);
                    connection = DriverManager.getConnection(url, DB_USERNAME, DB_PASSWORD);
                    System.out.println("✓ Connected to MySQL database: " + DB_NAME);
                    
                    // Verify tables exist, if not run setup
                    if (!setupCompleted) {
                        verifyAndSetupDatabase();
                        setupCompleted = true;
                    }
                    
                } catch (SQLException e) {
                    if (e.getMessage().contains("Unknown database")) {
                        // Database doesn't exist, create it
                        System.out.println("⚠ Database '" + DB_NAME + "' does not exist. Creating...");
                        createDatabaseAndSetup();
                    } else {
                        // Other error (likely credentials)
                        throw new SQLException(getDetailedErrorMessage(e), e);
                    }
                }
            }
            
            return connection;
            
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found! Please add mysql-connector-j-8.0.33.jar to classpath.", e);
        }
    }
    
    /**
     * Create database and run setup
     */
    private static void createDatabaseAndSetup() throws SQLException {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║     AUTO-SETUP: Creating Hospital Database               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");
        
        // Connect to MySQL server without database
        String serverUrl = String.format("jdbc:mysql://%s:%s/?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", 
                                        DB_HOST, DB_PORT);
        
        try (Connection serverConn = DriverManager.getConnection(serverUrl, DB_USERNAME, DB_PASSWORD);
             Statement stmt = serverConn.createStatement()) {
            
            // Create database
            System.out.println("[1/3] Creating database '" + DB_NAME + "'...");
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME + 
                             " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            System.out.println("      ✓ Database created\n");
            
            // Switch to new database
            stmt.execute("USE " + DB_NAME);
            
            // Run schema setup
            System.out.println("[2/3] Creating tables and schema...");
            runSchemaSetup(stmt);
            System.out.println("      ✓ Schema created\n");
            
            // Create default admin user
            System.out.println("[3/3] Creating default admin user...");
            createAdminUser(serverConn);
            System.out.println("      ✓ Admin user created\n");
            
            System.out.println("╔═══════════════════════════════════════════════════════════╗");
            System.out.println("║     ✓ DATABASE SETUP COMPLETE!                           ║");
            System.out.println("╚═══════════════════════════════════════════════════════════╝\n");
            System.out.println("📝 Default Login Credentials:");
            System.out.println("   Username: admin");
            System.out.println("   Password: admin123\n");
            
            // Now connect to the new database
            String url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", 
                                      DB_HOST, DB_PORT, DB_NAME);
            connection = DriverManager.getConnection(url, DB_USERNAME, DB_PASSWORD);
            setupCompleted = true;
            
        } catch (SQLException e) {
            throw new SQLException("Failed to create database. " + getDetailedErrorMessage(e), e);
        }
    }
    
    /**
     * Verify tables exist and create if missing
     */
    private static void verifyAndSetupDatabase() {
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SHOW TABLES LIKE 'users'")) {
            
            if (!rs.next()) {
                System.out.println("⚠ Database tables missing. Running setup...\n");
                runSchemaSetup(stmt);
                createAdminUser(connection);
                System.out.println("✓ Database setup completed\n");
            }
        } catch (SQLException e) {
            System.err.println("⚠ Warning: Could not verify database schema: " + e.getMessage());
        }
    }
    
    /**
     * Run complete schema setup
     */
    private static void runSchemaSetup(Statement stmt) throws SQLException {
        // Create users table
        stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "user_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "username VARCHAR(50) UNIQUE NOT NULL, " +
                    "password VARCHAR(255) NOT NULL, " +
                    "role VARCHAR(50) DEFAULT 'Staff', " +
                    "full_name VARCHAR(100), " +
                    "email VARCHAR(100), " +
                    "phone VARCHAR(15), " +
                    "status VARCHAR(20) DEFAULT 'Active', " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP)");
        
        // Create patients table
        stmt.execute("CREATE TABLE IF NOT EXISTS patients (" +
                    "patient_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "patient_code VARCHAR(20) UNIQUE NOT NULL, " +
                    "first_name VARCHAR(50) NOT NULL, " +
                    "last_name VARCHAR(50) NOT NULL, " +
                    "date_of_birth DATE NOT NULL, " +
                    "gender ENUM('M', 'F', 'Other') NOT NULL, " +
                    "phone VARCHAR(15) NOT NULL, " +
                    "email VARCHAR(100), " +
                    "address TEXT, " +
                    "blood_group VARCHAR(5), " +
                    "emergency_contact VARCHAR(15), " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        
        // Add all other essential tables (departments, doctors, appointments, bills, medicines)
        createAllTables(stmt);
    }
    
    /**
     * Create all required tables
     */
    private static void createAllTables(Statement stmt) throws SQLException {
        String[] tables = {
            // Departments
            "CREATE TABLE IF NOT EXISTS departments (" +
            "department_id INT PRIMARY KEY AUTO_INCREMENT, " +
            "department_code VARCHAR(20) UNIQUE, " +
            "department_name VARCHAR(100) NOT NULL, " +
            "head_doctor_id INT NULL, " +
            "location VARCHAR(200), " +
            "floor_number VARCHAR(10), " +
            "contact_number VARCHAR(15), " +
            "extension VARCHAR(10), " +
            "email VARCHAR(100), " +
            "description TEXT, " +
            "status VARCHAR(20) DEFAULT 'Active', " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
            
            // Doctors
            "CREATE TABLE IF NOT EXISTS doctors (" +
            "doctor_id INT PRIMARY KEY AUTO_INCREMENT, " +
            "doctor_code VARCHAR(20) UNIQUE, " +
            "first_name VARCHAR(50) NOT NULL, " +
            "last_name VARCHAR(50) NOT NULL, " +
            "specialization VARCHAR(100), " +
            "qualification VARCHAR(200), " +
            "phone_number VARCHAR(15), " +
            "email VARCHAR(100), " +
            "department_id INT, " +
            "consultation_fee DECIMAL(10,2), " +
            "availability_monday BOOLEAN DEFAULT TRUE, " +
            "availability_tuesday BOOLEAN DEFAULT TRUE, " +
            "availability_wednesday BOOLEAN DEFAULT TRUE, " +
            "availability_thursday BOOLEAN DEFAULT TRUE, " +
            "availability_friday BOOLEAN DEFAULT TRUE, " +
            "availability_saturday BOOLEAN DEFAULT FALSE, " +
            "availability_sunday BOOLEAN DEFAULT FALSE, " +
            "shift_start_time TIME, " +
            "shift_end_time TIME, " +
            "room_number VARCHAR(20), " +
            "status VARCHAR(20) DEFAULT 'Active', " +
            "years_of_experience INT DEFAULT 0, " +
            "joining_date DATE, " +
            "license_number VARCHAR(50), " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
            "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP)",
            
            // Medicines
            "CREATE TABLE IF NOT EXISTS medicines (" +
            "medicine_id INT PRIMARY KEY AUTO_INCREMENT, " +
            "medicine_code VARCHAR(20) UNIQUE, " +
            "medicine_name VARCHAR(100) NOT NULL, " +
            "generic_name VARCHAR(100), " +
            "category VARCHAR(50), " +
            "dosage_form VARCHAR(50), " +
            "strength VARCHAR(50), " +
            "manufacturer VARCHAR(100), " +
            "unit_price DECIMAL(10,2), " +
            "stock_quantity INT DEFAULT 0, " +
            "reorder_level INT DEFAULT 10, " +
            "batch_number VARCHAR(50), " +
            "expiry_date DATE, " +
            "storage_conditions VARCHAR(200), " +
            "status VARCHAR(20) DEFAULT 'Active', " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
            
            // Appointments
            "CREATE TABLE IF NOT EXISTS appointments (" +
            "appointment_id INT PRIMARY KEY AUTO_INCREMENT, " +
            "appointment_number VARCHAR(20) UNIQUE, " +
            "patient_id INT NOT NULL, " +
            "doctor_id INT NOT NULL, " +
            "appointment_date DATE NOT NULL, " +
            "appointment_time TIME NOT NULL, " +
            "appointment_type VARCHAR(50), " +
            "chief_complaint TEXT, " +
            "status VARCHAR(20) DEFAULT 'Scheduled', " +
            "notes TEXT, " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
            
            // Bills
            "CREATE TABLE IF NOT EXISTS bills (" +
            "bill_id INT PRIMARY KEY AUTO_INCREMENT, " +
            "bill_number VARCHAR(20) UNIQUE, " +
            "patient_id INT NOT NULL, " +
            "bill_date DATE NOT NULL, " +
            "total_amount DECIMAL(10,2), " +
            "tax_amount DECIMAL(10,2), " +
            "discount_amount DECIMAL(10,2), " +
            "net_amount DECIMAL(10,2), " +
            "payment_status VARCHAR(20) DEFAULT 'Pending', " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
        };
        
        for (String sql : tables) {
            stmt.execute(sql);
        }
    }
    
    /**
     * Create default admin user
     */
    private static void createAdminUser(Connection conn) throws SQLException {
        // Check if admin exists
        try (PreparedStatement check = conn.prepareStatement("SELECT COUNT(*) FROM users WHERE username = 'admin'");
             ResultSet rs = check.executeQuery()) {
            
            if (rs.next() && rs.getInt(1) == 0) {
                // Hash password using Base64 (matching PasswordEncoder)
                String hashedPassword = hashPasswordBase64("admin123");
                
                String insertSql = "INSERT INTO users (username, password, role, full_name, email, status) " +
                                  "VALUES ('admin', ?, 'Admin', 'System Administrator', 'admin@hospital.com', 'Active')";
                
                try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                    pstmt.setString(1, hashedPassword);
                    pstmt.executeUpdate();
                }
            }
        }
    }
    
    /**
     * Hash password using SHA-256 with Base64 encoding
     */
    private static String hashPasswordBase64(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            return java.util.Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
    
    /**
     * Get detailed error message for common connection issues
     */
    private static String getDetailedErrorMessage(SQLException e) {
        String message = "\n╔═══════════════════════════════════════════════════════════╗\n";
        message += "║     DATABASE CONNECTION ERROR                             ║\n";
        message += "╚═══════════════════════════════════════════════════════════╝\n\n";
        
        if (e.getMessage().contains("Access denied")) {
            message += "❌ Invalid MySQL credentials!\n\n";
            message += "Current settings:\n";
            message += "  Host: " + DB_HOST + ":" + DB_PORT + "\n";
            message += "  Username: " + DB_USERNAME + "\n";
            message += "  Password: " + (DB_PASSWORD.isEmpty() ? "(empty)" : "***") + "\n\n";
            message += "Solutions:\n";
            message += "1. Check your MySQL username/password\n";
            message += "2. Create a 'db.properties' file with correct credentials:\n";
            message += "   db.host=localhost\n";
            message += "   db.port=3306\n";
            message += "   db.username=root\n";
            message += "   db.password=yourpassword\n\n";
        } else if (e.getMessage().contains("Communications link failure")) {
            message += "❌ Cannot connect to MySQL server!\n\n";
            message += "Please check:\n";
            message += "1. Is MySQL server running?\n";
            message += "2. Is it listening on port " + DB_PORT + "?\n";
            message += "3. Check firewall settings\n\n";
        } else {
            message += "Error: " + e.getMessage() + "\n\n";
        }
        
        return message;
    }
    
    /**
     * Test connection and print status
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Database connection successful!");
                return true;
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return false;
    }
    
    /**
     * Close connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
