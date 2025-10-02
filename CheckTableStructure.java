import java.sql.*;

public class CheckTableStructure {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hospital";
        String user = "root";
        String password = "abhi@2006";
        
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to database: hospital\n");
            
            // Get metadata for patients table
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet columns = metaData.getColumns(null, null, "patients", null);
            
            System.out.println("=== PATIENTS TABLE STRUCTURE ===");
            System.out.printf("%-30s %-20s %-10s %-10s%n", "COLUMN_NAME", "DATA_TYPE", "SIZE", "NULLABLE");
            System.out.println("=".repeat(80));
            
            while (columns.next()) {
                String columnName = columns.getString("COLUMN_NAME");
                String dataType = columns.getString("TYPE_NAME");
                int size = columns.getInt("COLUMN_SIZE");
                String nullable = columns.getString("IS_NULLABLE");
                
                System.out.printf("%-30s %-20s %-10d %-10s%n", columnName, dataType, size, nullable);
            }
            
            System.out.println("\n=== SAMPLE QUERY ===");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM patients LIMIT 1");
            
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            
            System.out.println("Column count: " + columnCount);
            for (int i = 1; i <= columnCount; i++) {
                System.out.println(i + ". " + rsmd.getColumnName(i) + " (" + rsmd.getColumnTypeName(i) + ")");
            }
            
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
