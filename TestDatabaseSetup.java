/**
 * Test Database Connection and Auto-Setup
 * Run this to verify your database configuration
 */
public class TestDatabaseSetup {
    
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("   Hospital Management System - Database Test");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        System.out.println("Testing database connection...\n");
        
        boolean success = DatabaseConnectionManager.testConnection();
        
        if (success) {
            System.out.println("\n✅ SUCCESS! Database is ready!");
            System.out.println("\nYou can now run the application:");
            System.out.println("  java -cp \".;mysql-connector-j-8.0.33.jar\" HospitalGUI");
            System.out.println("\nDefault login credentials:");
            System.out.println("  Username: admin");
            System.out.println("  Password: admin123");
        } else {
            System.out.println("\n❌ FAILED! Please check the error messages above.");
            System.out.println("\nTroubleshooting:");
            System.out.println("1. Verify MySQL is running");
            System.out.println("2. Check your credentials in db.properties");
            System.out.println("3. Ensure you have mysql-connector-j-8.0.33.jar");
        }
        
        System.out.println("\n═══════════════════════════════════════════════════════════");
    }
}
