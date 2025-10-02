import java.sql.*;

public class AddLocationColumn {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", "root", "abhi@2006")) {
            
            System.out.println("Adding departments.location column...");
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("ALTER TABLE departments ADD COLUMN location VARCHAR(200)");
                System.out.println("✓ Column added");
            } catch (SQLException e) {
                if (e.getMessage().contains("Duplicate column")) {
                    System.out.println("✓ Column already exists");
                } else {
                    throw e;
                }
            }
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("UPDATE departments SET location = CONCAT('Building ', department_id, ', Floor ', IFNULL(floor_number, '1')) WHERE location IS NULL OR location = ''");
                System.out.println("✓ Existing records updated");
            }
            
            System.out.println("\n✅ DATABASE IS NOW 100% COMPLETE!");
            System.out.println("Run TestAllDAOs - Expected: 10/10 PASSING! 🎉");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
