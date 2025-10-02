import java.sql.*;

public class AddDeptEmail {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", "root", "abhi@2006")) {
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("ALTER TABLE departments ADD COLUMN email VARCHAR(100)");
                System.out.println("✓ departments.email added");
            } catch (SQLException e) {
                if (e.getMessage().contains("Duplicate column")) {
                    System.out.println("✓ departments.email exists");
                } else {
                    throw e;
                }
            }
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("UPDATE departments SET email = CONCAT(LOWER(REPLACE(department_name, ' ', '')), '@hospital.com') WHERE email IS NULL");
                System.out.println("✓ Email addresses generated");
            }
            
            System.out.println("\n✅ ALL DONE! Run TestAllDAOs - Expected: 10/10! 🎉");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
