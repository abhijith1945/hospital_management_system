-- Hospital Management System Database Setup
-- Run this script to create the database and tables

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS hospital;
USE hospital;

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS bill_items;
DROP TABLE IF EXISTS bills;
DROP TABLE IF EXISTS prescription_medicines;
DROP TABLE IF EXISTS prescriptions;
DROP TABLE IF EXISTS medical_records;
DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS medicines;
DROP TABLE IF EXISTS patients;
DROP TABLE IF EXISTS doctors;
DROP TABLE IF EXISTS departments;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS roles;

-- Create Roles table
CREATE TABLE roles (
    role_id INT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) UNIQUE NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Users table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    role_id INT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMP NULL,
    FOREIGN KEY (role_id) REFERENCES roles(role_id)
);

-- Create Departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY AUTO_INCREMENT,
    department_name VARCHAR(100) NOT NULL,
    description TEXT,
    head_doctor_id INT NULL,
    phone VARCHAR(15),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Doctors table
CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    specialization VARCHAR(100),
    qualification VARCHAR(200),
    phone VARCHAR(15),
    email VARCHAR(100),
    consultation_fee DECIMAL(10,2),
    department_id INT,
    is_available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- Create Patients table
CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_code VARCHAR(20) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('M', 'F', 'Other') NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    address TEXT,
    blood_group VARCHAR(5),
    emergency_contact VARCHAR(15),
    insurance_provider VARCHAR(100),
    insurance_policy_number VARCHAR(50),
    allergies TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create Appointments table
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    appointment_type ENUM('New Visit', 'Follow-up', 'Emergency', 'Consultation') DEFAULT 'New Visit',
    status ENUM('Scheduled', 'Confirmed', 'Completed', 'Cancelled') DEFAULT 'Scheduled',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);

-- Create Medical Records table
CREATE TABLE medical_records (
    record_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_id INT,
    visit_date DATE NOT NULL,
    chief_complaint TEXT,
    diagnosis TEXT,
    treatment_plan TEXT,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id)
);

-- Create Medicines table
CREATE TABLE medicines (
    medicine_id INT PRIMARY KEY AUTO_INCREMENT,
    medicine_name VARCHAR(100) NOT NULL,
    generic_name VARCHAR(100),
    category VARCHAR(50),
    manufacturer VARCHAR(100),
    unit_price DECIMAL(10,2) NOT NULL,
    stock_quantity INT DEFAULT 0,
    reorder_level INT DEFAULT 10,
    expiry_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Prescriptions table
CREATE TABLE prescriptions (
    prescription_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    medical_record_id INT,
    prescription_date DATE NOT NULL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(record_id)
);

-- Create Prescription Medicines table
CREATE TABLE prescription_medicines (
    prescription_medicine_id INT PRIMARY KEY AUTO_INCREMENT,
    prescription_id INT NOT NULL,
    medicine_id INT NOT NULL,
    dosage VARCHAR(50),
    frequency VARCHAR(50),
    duration VARCHAR(50),
    instructions TEXT,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(prescription_id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(medicine_id)
);

-- Create Bills table
CREATE TABLE bills (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    bill_date DATE NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    tax DECIMAL(10,2) DEFAULT 0,
    discount DECIMAL(10,2) DEFAULT 0,
    total_amount DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(50),
    payment_status ENUM('Pending', 'Paid', 'Cancelled') DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
);

-- Create Bill Items table
CREATE TABLE bill_items (
    bill_item_id INT PRIMARY KEY AUTO_INCREMENT,
    bill_id INT NOT NULL,
    description VARCHAR(200) NOT NULL,
    quantity INT DEFAULT 1,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (bill_id) REFERENCES bills(bill_id)
);

-- Insert default roles
INSERT INTO roles (role_name, description) VALUES
('Admin', 'Full system access'),
('Doctor', 'Access to patient records and appointments'),
('Receptionist', 'Patient registration and appointment booking'),
('Pharmacist', 'Medicine inventory management');

-- Insert default admin user (password: admin123)
-- Password hash is SHA-256 of "admin123"
INSERT INTO users (username, password_hash, email, role_id) VALUES
('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'admin@hospital.com', 1);

-- Insert sample departments
INSERT INTO departments (department_name, description, phone) VALUES
('Cardiology', 'Heart and cardiovascular diseases', '555-0101'),
('Neurology', 'Brain and nervous system disorders', '555-0102'),
('Orthopedics', 'Bone and joint treatments', '555-0103'),
('Pediatrics', 'Child healthcare', '555-0104'),
('General Medicine', 'General health consultations', '555-0105');

-- Insert sample doctors
INSERT INTO doctors (first_name, last_name, specialization, qualification, phone, email, consultation_fee, department_id) VALUES
('John', 'Smith', 'Cardiology', 'MD, FACC', '555-1001', 'dr.john.smith@hospital.com', 500.00, 1),
('Sarah', 'Johnson', 'Neurology', 'MD, PhD', '555-1002', 'dr.sarah.johnson@hospital.com', 600.00, 2),
('Mike', 'Brown', 'Orthopedics', 'MBBS, MS (Ortho)', '555-1003', 'dr.mike.brown@hospital.com', 450.00, 3);

-- Insert sample medicines
INSERT INTO medicines (medicine_name, generic_name, category, manufacturer, unit_price, stock_quantity, reorder_level, expiry_date) VALUES
('Paracetamol 500mg', 'Acetaminophen', 'Painkiller', 'Generic Pharma', 5.00, 500, 100, '2026-12-31'),
('Amoxicillin 250mg', 'Amoxicillin', 'Antibiotic', 'Beta Labs', 15.00, 200, 50, '2026-06-30'),
('Aspirin 75mg', 'Acetylsalicylic Acid', 'Cardiac', 'CardioMed', 8.00, 300, 75, '2026-09-30'),
('Insulin Glargine', 'Insulin', 'Diabetes', 'DiabetCare', 120.00, 50, 20, '2025-12-31');

-- Create indexes for better performance
CREATE INDEX idx_patients_code ON patients(patient_code);
CREATE INDEX idx_patients_phone ON patients(phone);
CREATE INDEX idx_appointments_date ON appointments(appointment_date);
CREATE INDEX idx_medicines_name ON medicines(medicine_name);
CREATE INDEX idx_bills_date ON bills(bill_date);

-- Show success message
SELECT '✓ Database setup completed successfully!' AS Status;
SELECT COUNT(*) AS 'Roles Created' FROM roles;
SELECT COUNT(*) AS 'Users Created' FROM users;
SELECT COUNT(*) AS 'Departments Created' FROM departments;
SELECT COUNT(*) AS 'Doctors Added' FROM doctors;
SELECT COUNT(*) AS 'Medicines Added' FROM medicines;
