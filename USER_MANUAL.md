# Hospital Management System - User Manual

## 📋 Table of Contents
1. [Introduction](#introduction)
2. [System Requirements](#system-requirements)
3. [Installation Guide](#installation-guide)
4. [Login Instructions](#login-instructions)
5. [Module Overview](#module-overview)
6. [Feature Documentation](#feature-documentation)
7. [Troubleshooting](#troubleshooting)

---

## 🏥 Introduction

The Hospital Management System (HMS) is a comprehensive Java-based application designed to streamline hospital operations. It provides a complete solution for managing patients, doctors, appointments, billing, inventory, and generating reports.

### Key Features
- ✅ Patient Registration & Management
- ✅ Doctor Management with Specializations
- ✅ Appointment Scheduling & Tracking
- ✅ Billing with Multiple Payment Methods
- ✅ Medicine Inventory Management
- ✅ Comprehensive Reports & Analytics
- ✅ Secure Authentication & Authorization
- ✅ Role-Based Access Control

---

## 💻 System Requirements

### Software Requirements
- **Java Version**: Java SE 8 or higher (JDK 8+)
- **Database**: MySQL 5.7 or higher
- **Operating System**: Windows, macOS, or Linux

### Hardware Requirements
- **Processor**: Intel Core i3 or equivalent
- **RAM**: Minimum 4GB (8GB recommended)
- **Disk Space**: 500MB free space
- **Display**: 1366x768 or higher resolution

---

## ⚙️ Installation Guide

### Step 1: Install Java
1. Download Java JDK 8+ from Oracle website
2. Install and set JAVA_HOME environment variable
3. Verify installation: `java -version`

### Step 2: Install MySQL
1. Download MySQL Community Server
2. Install with default settings
3. Set root password: `abhi@2006`
4. Verify installation: `mysql --version`

### Step 3: Create Database
```sql
-- Open MySQL command line or workbench
CREATE DATABASE hospital;
USE hospital;

-- Tables are created automatically by the application
```

### Step 4: Add MySQL Connector
1. Download MySQL Connector/J (JDBC driver)
2. Place `mysql-connector-java-x.x.x.jar` in project classpath
3. Or add to build path in IDE

### Step 5: Compile and Run
```bash
# Compile all Java files
javac -cp ".;mysql-connector-java-x.x.x.jar" *.java

# Run the application
java -cp ".;mysql-connector-java-x.x.x.jar" FinalHospitalGUI
```

**Note**: On Linux/Mac, use `:` instead of `;` in classpath

---

## 🔐 Login Instructions

### Default Credentials
- **Username**: `admin`
- **Password**: `admin123`

### First Time Setup
1. Launch the application
2. Enter default credentials
3. Login to access dashboard
4. (Optional) Change password from User Profile

### Demo Mode
If database connection fails, the system automatically enters **Demo Mode** with sample data for testing purposes.

---

## 📦 Module Overview

### 1. Patient Management
**Purpose**: Manage patient records, registrations, and medical history

**Features**:
- Register new patients
- Search patients by ID or name
- View patient details
- Update patient information
- Track medical history

**How to Use**:
1. Click "👥 Patient Management" from dashboard
2. Fill patient registration form:
   - First Name, Last Name
   - Date of Birth (YYYY-MM-DD)
   - Gender (M/F/Other)
   - Phone Number (10 digits)
   - Email Address
   - Blood Group
   - Address
3. Click "Add Patient" to save
4. Use search to find existing patients

---

### 2. Doctor Management
**Purpose**: Manage doctor profiles and specializations

**Features**:
- Add new doctors
- View doctor directory
- Update doctor information
- Track specializations
- Manage consultation fees

**How to Use**:
1. Click "⚕️ Doctor Management" from dashboard
2. Fill doctor form:
   - First Name, Last Name
   - Specialization (Cardiology, Neurology, etc.)
   - Qualification (MBBS, MD, etc.)
   - Phone Number
   - Email Address
   - Consultation Fee
   - Department
3. Click "Add Doctor" to save
4. View all doctors in table below

**Available Specializations**:
- Cardiology
- Neurology
- Orthopedics
- Pediatrics
- General Medicine

---

### 3. Appointment Scheduling
**Purpose**: Schedule and manage patient appointments

**Features**:
- Book new appointments
- View scheduled appointments
- Update appointment status
- Cancel appointments
- Track appointment history

**How to Use**:
1. Click "📅 Appointments" from dashboard
2. Fill appointment form:
   - Patient ID (from patient management)
   - Doctor ID (from doctor management)
   - Date (YYYY-MM-DD format, future dates only)
   - Time (HH:MM format, 24-hour)
   - Type (New Visit, Follow-up, Emergency, Consultation)
   - Status (Scheduled, Confirmed, Completed, Cancelled)
   - Notes (optional)
3. Click "Book Appointment"
4. View all appointments in table

**Validations**:
- Cannot book appointments in the past
- Patient must exist in system
- Doctor must be available

---

### 4. Billing System
**Purpose**: Generate bills and process payments

**Features**:
- Create bills for services
- Multiple payment methods
- Payment tracking
- Bill history
- Outstanding bills management

**Payment Methods**:
1. **Cash Payment**: Immediate cash payment
2. **Card Payment**: Credit/Debit card payments
3. **UPI Payment**: UPI ID-based payments
4. **Insurance Payment**: Insurance claim processing
5. **Cheque Payment**: Cheque number tracking
6. **Online Payment**: Online transaction processing

**How to Use**:
1. Click "💰 Billing" from dashboard
2. Select payment method from dropdown
3. Enter bill details:
   - Bill ID
   - Amount
   - Payment-specific information (UPI ID, Card number, etc.)
4. Click "Process Payment"
5. View transaction result

**Billing Features**:
- Automatic bill calculation
- Tax and discount application
- Payment receipt generation
- Pending bills tracking

---

### 5. Inventory Management
**Purpose**: Manage medicine stock and supplies

**Features**:
- Add new medicines
- Track stock levels
- Low stock alerts
- Stock reorder management
- Medicine categories

**How to Use**:
1. Click "💊 Inventory" from dashboard
2. Fill medicine form:
   - Medicine Name
   - Generic Name
   - Category (Antibiotic, Painkiller, Vitamin, etc.)
   - Unit Price
   - Stock Quantity
   - Reorder Level
3. Click "Add Medicine"
4. View inventory table (low stock items in RED)
5. Click "Show Low Stock Alert" for reorder list

**Stock Management**:
- **Green rows**: Sufficient stock
- **Red rows**: Low stock (below reorder level)
- **Alerts**: Automatic low stock notifications

**Medicine Categories**:
- Antibiotic
- Painkiller
- Vitamin
- Cardiac
- Diabetes
- Other

---

### 6. Reports & Analytics
**Purpose**: Generate comprehensive reports and insights

**Available Reports**:

#### 1. Dashboard Summary
- Patient overview statistics
- Financial summary
- Inventory status
- Appointment statistics

#### 2. Patient Statistics
- Total patient count
- Gender distribution
- Blood group distribution
- Age group analysis

#### 3. Financial Report
- Revenue breakdown
- Payment method analysis
- Outstanding bills
- Monthly earnings

#### 4. Inventory Report
- Stock status
- Low stock medicines
- Expired items
- Category-wise breakdown
- Inventory value

#### 5. Appointment Analytics
- Appointment statistics
- Completion rates
- Cancellation analysis
- Busiest days and peak hours
- Appointment type breakdown

#### 6. Doctor Performance
- Top performing doctors
- Department-wise statistics
- Patient load analysis
- Revenue per doctor

#### 7. Detailed System Report
- Complete overview of all modules
- Combined statistics
- Comprehensive analysis

**How to Generate Reports**:
1. Click "📊 Reports" from dashboard
2. Select report type from dropdown
3. Click "Generate Report"
4. View report in text area

**Report Actions**:
- **💾 Export to CSV**: Save report as CSV file
- **🖨️ Print Report**: Print directly
- **Copy**: Copy report text for external use

---

## 🔧 Troubleshooting

### Issue: Database Connection Failed
**Solution**:
1. Verify MySQL is running
2. Check database credentials (username: root, password: abhi@2006)
3. Ensure database 'hospital' exists
4. Verify MySQL Connector JAR is in classpath

**Alternative**: Application runs in Demo Mode with sample data

---

### Issue: MySQL Connector Not Found
**Solution**:
1. Download MySQL Connector/J from official website
2. Add JAR to project classpath:
   ```bash
   javac -cp ".;mysql-connector-java-x.x.x.jar" *.java
   java -cp ".;mysql-connector-java-x.x.x.jar" FinalHospitalGUI
   ```

---

### Issue: Login Failed
**Solution**:
1. Use default credentials: admin / admin123
2. Verify database connection
3. Check if User table is populated

---

### Issue: Tables Not Displayed
**Solution**:
1. Ensure data exists in database
2. Refresh the panel
3. Check database connection
4. Verify DAO methods are working

---

### Issue: Date Format Error
**Solution**:
- Use **YYYY-MM-DD** format for dates (e.g., 2024-12-25)
- Use **HH:MM** format for time (e.g., 14:30)
- Do not use past dates for appointments

---

## 📞 Support & Contact

For technical support or queries:
- **Developer**: Hospital Management System Team
- **Version**: 1.0 - Complete Edition
- **Release Date**: 2024

---

## 📝 License

This is an educational project for learning Java Swing and database management.

---

## ✅ Quick Reference

### Keyboard Shortcuts
- **Enter**: Submit form (on login screen)
- **Escape**: Close dialogs
- **Ctrl+P**: Print report (when in reports module)

### Color Coding
- 🟢 **Green**: Success, Sufficient stock
- 🔴 **Red**: Error, Low stock, Critical
- 🟡 **Yellow**: Warning, Attention needed
- 🔵 **Blue**: Information, Normal status

### Data Validation
- Phone: 10 digits only
- Email: Valid email format (example@domain.com)
- Date: YYYY-MM-DD format
- Time: HH:MM format (24-hour)
- Amount: Positive numbers only

---

**End of User Manual**

*For detailed technical documentation, refer to the Developer Guide*
