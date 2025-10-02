import java.sql.*;

/**
 * Database Setup Utility
 * Creates all required tables for Hospital Management System
 */
public class SetupDatabase {
    
    public static void main(String[] args) {
        System.out.println("===================================================");
        System.out.println("  Hospital Management System - Database Setup");
        System.out.println("===================================================\n");
        
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect to MySQL server (without specifying database)
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/", "root", "abhi@2006");
            Statement stmt = conn.createStatement();
            
            // Create database if not exists
            System.out.println("[1/3] Creating database 'hospital'...");
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS hospital");
            System.out.println("✓ Database created/verified\n");
            
            // Connect to hospital database
            conn.close();
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", "root", "abhi@2006");
            stmt = conn.createStatement();
            
            System.out.println("[2/3] Creating tables...");
            
            // Create tables (in correct order due to foreign keys)
            String[] createTableSQL = {
                // Roles table
                "CREATE TABLE IF NOT EXISTS roles (" +
                "role_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "role_name VARCHAR(50) UNIQUE NOT NULL, " +
                "description TEXT, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                
                // Users table
                "CREATE TABLE IF NOT EXISTS users (" +
                "user_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "username VARCHAR(50) UNIQUE NOT NULL, " +
                "password_hash VARCHAR(255) NOT NULL, " +
                "email VARCHAR(100), " +
                "role_id INT, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "last_login TIMESTAMP NULL, " +
                "FOREIGN KEY (role_id) REFERENCES roles(role_id))",
                
                // Departments table
                "CREATE TABLE IF NOT EXISTS departments (" +
                "department_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "department_name VARCHAR(100) NOT NULL, " +
                "description TEXT, " +
                "head_doctor_id INT NULL, " +
                "phone VARCHAR(15), " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                
                // Doctors table
                "CREATE TABLE IF NOT EXISTS doctors (" +
                "doctor_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "user_id INT, " +
                "first_name VARCHAR(50) NOT NULL, " +
                "last_name VARCHAR(50) NOT NULL, " +
                "specialization VARCHAR(100), " +
                "qualification VARCHAR(200), " +
                "phone VARCHAR(15), " +
                "email VARCHAR(100), " +
                "consultation_fee DECIMAL(10,2), " +
                "department_id INT, " +
                "is_available BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (department_id) REFERENCES departments(department_id))",
                
                // Patients table
                "CREATE TABLE IF NOT EXISTS patients (" +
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
                "insurance_provider VARCHAR(100), " +
                "insurance_policy_number VARCHAR(50), " +
                "allergies TEXT, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP)",
                
                // Appointments table
                "CREATE TABLE IF NOT EXISTS appointments (" +
                "appointment_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "patient_id INT NOT NULL, " +
                "doctor_id INT NOT NULL, " +
                "appointment_date DATE NOT NULL, " +
                "appointment_time TIME NOT NULL, " +
                "appointment_type ENUM('New Visit', 'Follow-up', 'Emergency', 'Consultation') DEFAULT 'New Visit', " +
                "status ENUM('Scheduled', 'Confirmed', 'Completed', 'Cancelled') DEFAULT 'Scheduled', " +
                "notes TEXT, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (patient_id) REFERENCES patients(patient_id), " +
                "FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id))",
                
                // Medicines table
                "CREATE TABLE IF NOT EXISTS medicines (" +
                "medicine_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "medicine_name VARCHAR(100) NOT NULL, " +
                "generic_name VARCHAR(100), " +
                "category VARCHAR(50), " +
                "manufacturer VARCHAR(100), " +
                "unit_price DECIMAL(10,2) NOT NULL, " +
                "stock_quantity INT DEFAULT 0, " +
                "reorder_level INT DEFAULT 10, " +
                "expiry_date DATE, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                
                // Bills table
                "CREATE TABLE IF NOT EXISTS bills (" +
                "bill_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "patient_id INT NOT NULL, " +
                "bill_date DATE NOT NULL, " +
                "subtotal DECIMAL(10,2) NOT NULL, " +
                "tax DECIMAL(10,2) DEFAULT 0, " +
                "discount DECIMAL(10,2) DEFAULT 0, " +
                "total_amount DECIMAL(10,2) NOT NULL, " +
                "payment_method VARCHAR(50), " +
                "payment_status ENUM('Pending', 'Paid', 'Cancelled') DEFAULT 'Pending', " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (patient_id) REFERENCES patients(patient_id))",
                
                // Medical Records table
                "CREATE TABLE IF NOT EXISTS medical_records (" +
                "record_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "patient_id INT NOT NULL, " +
                "doctor_id INT NOT NULL, " +
                "appointment_id INT, " +
                "visit_date DATE NOT NULL, " +
                "chief_complaint TEXT, " +
                "diagnosis TEXT, " +
                "treatment_plan TEXT, " +
                "notes TEXT, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (patient_id) REFERENCES patients(patient_id), " +
                "FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id))"
            };
            
            for (String sql : createTableSQL) {
                stmt.executeUpdate(sql);
            }
            System.out.println("✓ All tables created\n");
            
            System.out.println("[3/3] Inserting initial data...");
            
            // Insert default roles
            stmt.executeUpdate("INSERT IGNORE INTO roles (role_name, description) VALUES " +
                "('Admin', 'Full system access'), " +
                "('Doctor', 'Access to patient records'), " +
                "('Receptionist', 'Patient registration'), " +
                "('Pharmacist', 'Inventory management')");
            
            // Insert admin user (password: admin123 - SHA-256 hash)
            stmt.executeUpdate("INSERT IGNORE INTO users (username, password_hash, email, role_id) VALUES " +
                "('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'admin@hospital.com', 1)");
            
            // Insert departments
            stmt.executeUpdate("INSERT IGNORE INTO departments (department_name, description, phone) VALUES " +
                "('Cardiology', 'Heart diseases', '555-0101'), " +
                "('Neurology', 'Brain disorders', '555-0102'), " +
                "('Orthopedics', 'Bone treatments', '555-0103'), " +
                "('Pediatrics', 'Child healthcare', '555-0104'), " +
                "('General', 'General health', '555-0105')");
            
            // Insert sample doctors
            stmt.executeUpdate("INSERT IGNORE INTO doctors (first_name, last_name, specialization, qualification, phone, email, consultation_fee, department_id) VALUES " +
                "('John', 'Smith', 'Cardiology', 'MD, FACC', '555-1001', 'dr.smith@hospital.com', 500.00, 1), " +
                "('Sarah', 'Johnson', 'Neurology', 'MD, PhD', '555-1002', 'dr.johnson@hospital.com', 600.00, 2), " +
                "('Mike', 'Brown', 'Orthopedics', 'MBBS, MS', '555-1003', 'dr.brown@hospital.com', 450.00, 3)");
            
            // Insert sample medicines
            stmt.executeUpdate("INSERT IGNORE INTO medicines (medicine_name, generic_name, category, manufacturer, unit_price, stock_quantity, reorder_level, expiry_date) VALUES " +
                "('Paracetamol 500mg', 'Acetaminophen', 'Painkiller', 'Generic Pharma', 5.00, 500, 100, '2026-12-31'), " +
                "('Amoxicillin 250mg', 'Amoxicillin', 'Antibiotic', 'Beta Labs', 15.00, 200, 50, '2026-06-30'), " +
                "('Aspirin 75mg', 'Acetylsalicylic Acid', 'Cardiac', 'CardioMed', 8.00, 300, 75, '2026-09-30'), " +
                "('Insulin', 'Insulin Glargine', 'Diabetes', 'DiabetCare', 120.00, 50, 20, '2025-12-31')");
            
            System.out.println("✓ Initial data inserted\n");
            
            // Show summary
            System.out.println("===================================================");
            System.out.println("  Database Setup Completed Successfully!");
            System.out.println("===================================================");
            
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM roles");
            if (rs.next()) System.out.println("Roles created: " + rs.getInt(1));
            
            rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
            if (rs.next()) System.out.println("Users created: " + rs.getInt(1));
            
            rs = stmt.executeQuery("SELECT COUNT(*) FROM departments");
            if (rs.next()) System.out.println("Departments: " + rs.getInt(1));
            
            rs = stmt.executeQuery("SELECT COUNT(*) FROM doctors");
            if (rs.next()) System.out.println("Doctors: " + rs.getInt(1));
            
            rs = stmt.executeQuery("SELECT COUNT(*) FROM medicines");
            if (rs.next()) System.out.println("Medicines: " + rs.getInt(1));
            
            System.out.println("\n✓ Ready to use!");
            System.out.println("\nLogin with:");
            System.out.println("  Username: admin");
            System.out.println("  Password: admin123");
            
            conn.close();
            
        } catch (Exception e) {
            System.err.println("\n✗ Error setting up database:");
            e.printStackTrace();
        }
    }
}
