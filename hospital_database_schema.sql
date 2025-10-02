-- ========================================
-- HOSPITAL MANAGEMENT SYSTEM - DATABASE SCHEMA
-- Version: 2.0
-- Enterprise-Grade Full-Featured HMS
-- ========================================

-- Drop existing tables if they exist
DROP TABLE IF EXISTS medical_records;
DROP TABLE IF EXISTS prescriptions;
DROP TABLE IF EXISTS prescription_medicines;
DROP TABLE IF EXISTS bills;
DROP TABLE IF EXISTS bill_items;
DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS inventory;
DROP TABLE IF EXISTS medicines;
DROP TABLE IF EXISTS staff;
DROP TABLE IF EXISTS doctors;
DROP TABLE IF EXISTS patients;
DROP TABLE IF EXISTS departments;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS roles;

-- ========================================
-- 1. ROLES AND USERS (Authentication)
-- ========================================

CREATE TABLE roles (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role_id INT NOT NULL,
    email VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    last_login TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(role_id),
    INDEX idx_username (username),
    INDEX idx_role (role_id)
);

-- ========================================
-- 2. DEPARTMENTS
-- ========================================

CREATE TABLE departments (
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    head_doctor_id INT NULL,
    location VARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_dept_name (department_name)
);

-- ========================================
-- 3. PATIENTS
-- ========================================

CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_code VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    blood_group VARCHAR(5),
    phone_number VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    address TEXT,
    city VARCHAR(50),
    state VARCHAR(50),
    pincode VARCHAR(10),
    emergency_contact_name VARCHAR(100),
    emergency_contact_phone VARCHAR(15),
    emergency_contact_relation VARCHAR(50),
    marital_status ENUM('Single', 'Married', 'Divorced', 'Widowed'),
    occupation VARCHAR(100),
    insurance_provider VARCHAR(100),
    insurance_number VARCHAR(50),
    allergies TEXT,
    medical_history TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_patient_code (patient_code),
    INDEX idx_patient_name (first_name, last_name),
    INDEX idx_phone (phone_number)
);

-- ========================================
-- 4. DOCTORS
-- ========================================

CREATE TABLE doctors (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_code VARCHAR(20) NOT NULL UNIQUE,
    user_id INT NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    qualification VARCHAR(200) NOT NULL,
    experience_years INT,
    department_id INT NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    license_number VARCHAR(50) UNIQUE,
    consultation_fee DECIMAL(10,2) DEFAULT 0.00,
    available_days VARCHAR(100),
    available_time_from TIME,
    available_time_to TIME,
    room_number VARCHAR(20),
    is_active BOOLEAN DEFAULT TRUE,
    joining_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (department_id) REFERENCES departments(department_id),
    INDEX idx_doctor_code (doctor_code),
    INDEX idx_specialization (specialization),
    INDEX idx_department (department_id)
);

-- ========================================
-- 5. STAFF (Nurses, Receptionists, etc.)
-- ========================================

CREATE TABLE staff (
    staff_id INT AUTO_INCREMENT PRIMARY KEY,
    staff_code VARCHAR(20) NOT NULL UNIQUE,
    user_id INT NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    position VARCHAR(100) NOT NULL,
    department_id INT,
    phone_number VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    salary DECIMAL(10,2),
    shift_timing VARCHAR(50),
    is_active BOOLEAN DEFAULT TRUE,
    joining_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (department_id) REFERENCES departments(department_id),
    INDEX idx_staff_code (staff_code),
    INDEX idx_position (position)
);

-- ========================================
-- 6. APPOINTMENTS
-- ========================================

CREATE TABLE appointments (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    appointment_number VARCHAR(20) NOT NULL UNIQUE,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    appointment_type ENUM('New Visit', 'Follow-up', 'Emergency', 'Consultation', 'Procedure') DEFAULT 'New Visit',
    status ENUM('Scheduled', 'Confirmed', 'In Progress', 'Completed', 'Cancelled', 'No Show') DEFAULT 'Scheduled',
    reason_for_visit TEXT,
    symptoms TEXT,
    diagnosis TEXT,
    notes TEXT,
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (created_by) REFERENCES users(user_id),
    INDEX idx_appointment_num (appointment_number),
    INDEX idx_appointment_date (appointment_date),
    INDEX idx_patient (patient_id),
    INDEX idx_doctor (doctor_id),
    INDEX idx_status (status)
);

-- ========================================
-- 7. MEDICAL RECORDS
-- ========================================

CREATE TABLE medical_records (
    record_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_id INT,
    visit_date DATE NOT NULL,
    chief_complaint TEXT,
    present_illness TEXT,
    past_history TEXT,
    physical_examination TEXT,
    vital_signs TEXT,
    blood_pressure VARCHAR(20),
    temperature VARCHAR(10),
    pulse_rate VARCHAR(10),
    respiratory_rate VARCHAR(10),
    weight VARCHAR(10),
    height VARCHAR(10),
    diagnosis TEXT NOT NULL,
    treatment_plan TEXT,
    follow_up_date DATE,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id),
    INDEX idx_patient (patient_id),
    INDEX idx_doctor (doctor_id),
    INDEX idx_visit_date (visit_date)
);

-- ========================================
-- 8. MEDICINES
-- ========================================

CREATE TABLE medicines (
    medicine_id INT AUTO_INCREMENT PRIMARY KEY,
    medicine_code VARCHAR(20) NOT NULL UNIQUE,
    medicine_name VARCHAR(200) NOT NULL,
    generic_name VARCHAR(200),
    category VARCHAR(100),
    manufacturer VARCHAR(200),
    description TEXT,
    dosage_form VARCHAR(50),
    strength VARCHAR(50),
    unit_price DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    stock_quantity INT DEFAULT 0,
    reorder_level INT DEFAULT 10,
    expiry_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_medicine_code (medicine_code),
    INDEX idx_medicine_name (medicine_name),
    INDEX idx_category (category)
);

-- ========================================
-- 9. PRESCRIPTIONS
-- ========================================

CREATE TABLE prescriptions (
    prescription_id INT AUTO_INCREMENT PRIMARY KEY,
    prescription_number VARCHAR(20) NOT NULL UNIQUE,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_id INT,
    medical_record_id INT,
    prescription_date DATE NOT NULL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id),
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(record_id),
    INDEX idx_prescription_num (prescription_number),
    INDEX idx_patient (patient_id),
    INDEX idx_prescription_date (prescription_date)
);

CREATE TABLE prescription_medicines (
    prescription_medicine_id INT AUTO_INCREMENT PRIMARY KEY,
    prescription_id INT NOT NULL,
    medicine_id INT NOT NULL,
    dosage VARCHAR(100) NOT NULL,
    frequency VARCHAR(100) NOT NULL,
    duration VARCHAR(50) NOT NULL,
    quantity INT NOT NULL,
    instructions TEXT,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(prescription_id) ON DELETE CASCADE,
    FOREIGN KEY (medicine_id) REFERENCES medicines(medicine_id),
    INDEX idx_prescription (prescription_id)
);

-- ========================================
-- 10. BILLING
-- ========================================

CREATE TABLE bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    bill_number VARCHAR(20) NOT NULL UNIQUE,
    patient_id INT NOT NULL,
    appointment_id INT,
    bill_date DATE NOT NULL,
    due_date DATE,
    subtotal DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    tax_amount DECIMAL(10,2) DEFAULT 0.00,
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    paid_amount DECIMAL(10,2) DEFAULT 0.00,
    balance_amount DECIMAL(10,2) DEFAULT 0.00,
    payment_method ENUM('Cash', 'Card', 'UPI', 'Insurance', 'Cheque', 'Online') DEFAULT 'Cash',
    payment_status ENUM('Pending', 'Partially Paid', 'Paid', 'Cancelled', 'Refunded') DEFAULT 'Pending',
    payment_date DATE,
    transaction_id VARCHAR(100),
    notes TEXT,
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id),
    FOREIGN KEY (created_by) REFERENCES users(user_id),
    INDEX idx_bill_number (bill_number),
    INDEX idx_patient (patient_id),
    INDEX idx_bill_date (bill_date),
    INDEX idx_payment_status (payment_status)
);

CREATE TABLE bill_items (
    bill_item_id INT AUTO_INCREMENT PRIMARY KEY,
    bill_id INT NOT NULL,
    item_type ENUM('Consultation', 'Medicine', 'Test', 'Procedure', 'Room Charge', 'Other') NOT NULL,
    item_name VARCHAR(200) NOT NULL,
    item_description TEXT,
    quantity INT DEFAULT 1,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (bill_id) REFERENCES bills(bill_id) ON DELETE CASCADE,
    INDEX idx_bill (bill_id)
);

-- ========================================
-- 11. INVENTORY MANAGEMENT
-- ========================================

CREATE TABLE inventory (
    inventory_id INT AUTO_INCREMENT PRIMARY KEY,
    medicine_id INT NOT NULL,
    transaction_type ENUM('Purchase', 'Sale', 'Return', 'Adjustment', 'Expired') NOT NULL,
    quantity INT NOT NULL,
    transaction_date DATE NOT NULL,
    supplier_name VARCHAR(200),
    batch_number VARCHAR(50),
    expiry_date DATE,
    unit_cost DECIMAL(10,2),
    total_cost DECIMAL(10,2),
    reference_number VARCHAR(50),
    notes TEXT,
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (medicine_id) REFERENCES medicines(medicine_id),
    FOREIGN KEY (created_by) REFERENCES users(user_id),
    INDEX idx_medicine (medicine_id),
    INDEX idx_transaction_date (transaction_date)
);

-- ========================================
-- INSERT DEFAULT DATA
-- ========================================

-- Insert Roles
INSERT INTO roles (role_name, description) VALUES
('Admin', 'System Administrator with full access'),
('Doctor', 'Medical Doctor with patient care access'),
('Receptionist', 'Front desk staff managing appointments'),
('Pharmacist', 'Pharmacy staff managing medicines'),
('Nurse', 'Nursing staff assisting doctors'),
('Lab Technician', 'Laboratory staff handling tests');

-- Insert Default Admin User (password: admin123)
INSERT INTO users (username, password, role_id, email) VALUES
('admin', 'admin123', 1, 'admin@hospital.com');

-- Insert Departments
INSERT INTO departments (department_name, description, location, phone) VALUES
('Cardiology', 'Heart and cardiovascular system', 'Building A, Floor 2', '555-0101'),
('Neurology', 'Brain and nervous system', 'Building A, Floor 3', '555-0102'),
('Orthopedics', 'Bones and joints', 'Building B, Floor 1', '555-0103'),
('Pediatrics', 'Children healthcare', 'Building B, Floor 2', '555-0104'),
('General Medicine', 'General medical care', 'Building A, Floor 1', '555-0105'),
('Emergency', 'Emergency medical services', 'Ground Floor', '555-0911'),
('Surgery', 'Surgical procedures', 'Building C, Floor 2', '555-0106'),
('Gynecology', 'Women healthcare', 'Building B, Floor 3', '555-0107');

-- Insert Sample Medicines
INSERT INTO medicines (medicine_code, medicine_name, generic_name, category, manufacturer, dosage_form, strength, unit_price, stock_quantity) VALUES
('MED001', 'Paracetamol', 'Acetaminophen', 'Analgesic', 'PharmaCorp', 'Tablet', '500mg', 2.50, 500),
('MED002', 'Amoxicillin', 'Amoxicillin', 'Antibiotic', 'MediGen', 'Capsule', '250mg', 5.00, 300),
('MED003', 'Ibuprofen', 'Ibuprofen', 'Anti-inflammatory', 'HealthPharma', 'Tablet', '400mg', 3.00, 400),
('MED004', 'Aspirin', 'Acetylsalicylic Acid', 'Analgesic', 'PharmaCorp', 'Tablet', '75mg', 1.50, 600),
('MED005', 'Metformin', 'Metformin HCL', 'Antidiabetic', 'DiabetCare', 'Tablet', '500mg', 4.00, 250),
('MED006', 'Omeprazole', 'Omeprazole', 'Antacid', 'GastroMed', 'Capsule', '20mg', 6.00, 200),
('MED007', 'Atorvastatin', 'Atorvastatin', 'Statin', 'CardioHealth', 'Tablet', '10mg', 8.00, 150),
('MED008', 'Cetirizine', 'Cetirizine HCL', 'Antihistamine', 'AllergyFree', 'Tablet', '10mg', 2.00, 350);

-- Display confirmation
SELECT 'Database schema created successfully!' as Message;
SELECT 'Total Tables Created: 17' as Info;
SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA = DATABASE() ORDER BY TABLE_NAME;