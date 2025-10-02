import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton Database Connection Manager
 * NOW WITH AUTO-SETUP: Creates database and tables automatically if missing!
 * Provides centralized database connectivity for the HMS application
 */
public class DatabaseConnection {
    // Database configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "abhi@2006";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Singleton instance
    private static Connection connection = null;
    
    // Private constructor to prevent instantiation
    private DatabaseConnection() {
    }
    
    /**
     * Get database connection (Singleton pattern with AUTO-SETUP)
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            // Delegate to DatabaseConnectionManager for auto-setup features
            return DatabaseConnectionManager.getConnection();
        } catch (SQLException e) {
            // Fallback to original behavior if manager fails
            System.err.println("⚠ DatabaseConnectionManager failed, using fallback connection...");
            return getFallbackConnection();
        }
    }
    
    /**
     * Fallback connection method (original implementation)
     */
    private static Connection getFallbackConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC Driver
                Class.forName(DB_DRIVER);
                
                // Establish connection
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                System.out.println("✓ Connected to MySQL database: hospital");
            }
            return connection;
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            System.err.println("Please ensure mysql-connector-java-8.0.33.jar is in classpath");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            System.err.println("Please verify:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'hospital' exists");
            System.err.println("3. Username: root, Password: abhi@2006");
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection");
            e.printStackTrace();
        }
    }
    
    /**
     * Test database connection
     * @return true if connection successful
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Database connection test successful");
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("✗ Database connection test failed");
        return false;
    }
    
    /**
     * Check if required tables exist
     * @return true if all tables exist
     */
    public static boolean verifyDatabaseSchema() {
        try {
            Connection conn = getConnection();
            if (conn == null) return false;
            
            String[] requiredTables = {
                "roles", "users", "departments", "patients", "doctors", "staff",
                "appointments", "medical_records", "prescriptions", "prescription_medicines",
                "medicines", "bills", "bill_items", "inventory"
            };
            
            System.out.println("\nVerifying database schema...");
            for (String table : requiredTables) {
                String query = "SELECT 1 FROM " + table + " LIMIT 1";
                Statement stmt = conn.createStatement();
                stmt.executeQuery(query);
                stmt.close();
                System.out.println("✓ Table '" + table + "' exists");
            }
            
            System.out.println("✓ All required tables verified");
            return true;
            
        } catch (SQLException e) {
            System.err.println("✗ Database schema verification failed");
            System.err.println("Please run hospital_database_schema.sql to create required tables");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get database connection information
     */
    public static void printConnectionInfo() {
        System.out.println("\n========================================");
        System.out.println("    DATABASE CONNECTION INFO");
        System.out.println("========================================");
        System.out.println("Database URL: " + DB_URL);
        System.out.println("Username: " + DB_USERNAME);
        System.out.println("Driver: " + DB_DRIVER);
        System.out.println("========================================\n");
    }
    
    // Main method for testing
    public static void main(String[] args) {
        printConnectionInfo();
        
        if (testConnection()) {
            System.out.println("\n✓ Database is ready for HMS application!");
            verifyDatabaseSchema();
        } else {
            System.out.println("\n✗ Please fix database connection issues before running HMS");
        }
        
        closeConnection();
    }
}
