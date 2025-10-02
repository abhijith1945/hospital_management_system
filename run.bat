@echo off
echo ================================================================
echo   Hospital Management System - Complete Setup and Launch
echo ================================================================
echo.

echo [1/5] Setting up MySQL Database...
echo.
mysql -u root -pabhi@2006 < setup_database.sql 2>nul
if %errorlevel% neq 0 (
    echo WARNING: Database setup skipped or already exists
    echo Continuing with compilation...
)
echo.

echo [2/5] Compiling core classes...
javac -cp ".;mysql-connector-java-8.0.33.jar" -encoding UTF-8 Patient.java Doctor.java Department.java Medicine.java Appointment.java Bill.java BillItem.java User.java Role.java MedicalRecord.java Prescription.java PrescriptionMedicine.java 2>nul

echo [3/5] Compiling payment and data layers...
javac -cp ".;mysql-connector-java-8.0.33.jar" -encoding UTF-8 Payment.java CashPayment.java CardPayment.java UPIPayment.java InsurancePayment.java ChequePayment.java OnlinePayment.java DatabaseConnection.java PatientDAO.java 2>nul

echo [4/5] Compiling services and authentication...
javac -cp ".;mysql-connector-java-8.0.33.jar" -encoding UTF-8 PatientService.java AppointmentService.java BillingService.java InventoryService.java PasswordEncoder.java SessionManager.java LoginService.java 2>nul

echo [5/5] Compiling GUI modules...
javac -cp ".;mysql-connector-java-8.0.33.jar" -encoding UTF-8 GUIPanels.java CompletePanels.java ReportsModule.java HospitalGUI.java 2>nul

echo.
echo ================================================================
echo   Build Complete! Launching Application...
echo ================================================================
echo.
echo   Login Credentials:
echo   Username: admin
echo   Password: admin123
echo ================================================================
echo.

java -cp ".;mysql-connector-java-8.0.33.jar" HospitalGUI

pause
