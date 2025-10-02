import java.sql.*;
import java.util.List;

/**
 * Comprehensive test for ALL DAOs in the Hospital Management System
 * Tests: PatientDAO, DoctorDAO, DepartmentDAO, AppointmentDAO, MedicineDAO, BillDAO, UserDAO
 */
public class TestAllDAOs {
    
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("    COMPREHENSIVE DAO TESTING - HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("════════════════════════════════════════════════════════════════\n");
        
        int passedTests = 0;
        int totalTests = 0;
        
        // Test 1: PatientDAO
        System.out.println("【TEST 1】 PatientDAO - Add Patient");
        totalTests++;
        try {
            PatientDAO patientDAO = new PatientDAO();
            Patient patient = new Patient();
            patient.setFirstName("TestFirst");
            patient.setLastName("TestLast");
            patient.setGender("M"); // Database format
            patient.setBloodGroup("O+");
            patient.setPhoneNumber("9999999999");
            patient.setEmail("test@test.com");
            patient.setDateOfBirth(new java.sql.Date(System.currentTimeMillis() - 25L * 365 * 24 * 60 * 60 * 1000));
            patient.setAddress("Test Address");
            patient.setEmergencyContactPhone("8888888888");
            patient.setInsuranceNumber("INS123");
            patient.setActive(true);
            
            int id = patientDAO.addPatient(patient);
            if (id > 0 && patient.getPatientCode() != null && patient.getPatientCode().startsWith("PAT-")) {
                System.out.println("✓ SUCCESS: Patient added with ID: " + id + ", Code: " + patient.getPatientCode());
                passedTests++;
            } else {
                System.out.println("✗ FAILED: Patient not added properly");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 2: DepartmentDAO
        System.out.println("【TEST 2】 DepartmentDAO - Add Department");
        totalTests++;
        try {
            DepartmentDAO deptDAO = new DepartmentDAO();
            Department dept = new Department();
            dept.setDepartmentName("Cardiology Test");
            dept.setFloorNumber("3"); // floorNumber is String type
            dept.setContactNumber("1234567890");
            dept.setExtension("301");
            dept.setStatus("Active");
            
            int id = deptDAO.addDepartment(dept);
            if (id > 0 && dept.getDepartmentCode() != null && dept.getDepartmentCode().startsWith("DEPT-")) {
                System.out.println("✓ SUCCESS: Department added with ID: " + id + ", Code: " + dept.getDepartmentCode());
                passedTests++;
            } else {
                System.out.println("✗ FAILED: Department not added properly");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 3: DoctorDAO
        System.out.println("【TEST 3】 DoctorDAO - Add Doctor");
        totalTests++;
        try {
            DoctorDAO doctorDAO = new DoctorDAO();
            Doctor doctor = new Doctor();
            doctor.setFirstName("Dr. John");
            doctor.setLastName("Smith");
            doctor.setGender("M");
            doctor.setSpecialization("Cardiology");
            doctor.setQualification("MD");
            doctor.setLicenseNumber("LIC123456");
            doctor.setEmail("drsmith@hospital.com");
            doctor.setPhoneNumber("9876543210");
            doctor.setConsultationFee(500.0);
            doctor.setYearsOfExperience(10);
            doctor.setJoiningDate(new java.sql.Date(System.currentTimeMillis()));
            doctor.setAvailableMonday(true);
            doctor.setAvailableTuesday(true);
            doctor.setAvailableWednesday(true);
            doctor.setAvailableThursday(true);
            doctor.setAvailableFriday(true);
            doctor.setAvailableSaturday(false);
            doctor.setAvailableSunday(false);
            doctor.setShiftStartTime(java.sql.Time.valueOf("09:00:00"));
            doctor.setShiftEndTime(java.sql.Time.valueOf("17:00:00"));
            doctor.setRoomNumber("301");
            doctor.setStatus("Active");
            
            int id = doctorDAO.addDoctor(doctor);
            if (id > 0 && doctor.getDoctorCode() != null && doctor.getDoctorCode().startsWith("DOC-")) {
                System.out.println("✓ SUCCESS: Doctor added with ID: " + id + ", Code: " + doctor.getDoctorCode());
                passedTests++;
            } else {
                System.out.println("✗ FAILED: Doctor not added properly");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 4: MedicineDAO
        System.out.println("【TEST 4】 MedicineDAO - Add Medicine");
        totalTests++;
        try {
            MedicineDAO medicineDAO = new MedicineDAO();
            Medicine medicine = new Medicine();
            medicine.setMedicineName("Aspirin Test");
            medicine.setManufacturer("PharmaCorp");
            medicine.setCategory("Pain Relief");
            medicine.setUnitPrice(50.0);
            medicine.setStockQuantity(100);
            medicine.setReorderLevel(20);
            medicine.setExpiryDate(new java.sql.Date(System.currentTimeMillis() + 365L * 24 * 60 * 60 * 1000));
            
            int id = medicineDAO.addMedicine(medicine);
            if (id > 0 && medicine.getMedicineCode() != null && medicine.getMedicineCode().startsWith("MED-")) {
                System.out.println("✓ SUCCESS: Medicine added with ID: " + id + ", Code: " + medicine.getMedicineCode());
                passedTests++;
            } else {
                System.out.println("✗ FAILED: Medicine not added properly");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 5: AppointmentDAO
        System.out.println("【TEST 5】 AppointmentDAO - Add Appointment");
        totalTests++;
        try {
            AppointmentDAO appointmentDAO = new AppointmentDAO();
            
            // First get a patient and doctor ID
            PatientDAO patientDAO = new PatientDAO();
            DoctorDAO doctorDAO = new DoctorDAO();
            
            List<Patient> patients = patientDAO.getAllPatients();
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            
            if (patients.isEmpty() || doctors.isEmpty()) {
                System.out.println("⚠ WARNING: Need existing patient and doctor to test appointments");
            } else {
                Appointment appointment = new Appointment();
                appointment.setPatientId(patients.get(0).getPatientId());
                appointment.setDoctorId(doctors.get(0).getDoctorId());
                appointment.setAppointmentDate(new java.sql.Date(System.currentTimeMillis() + 24L * 60 * 60 * 1000));
                appointment.setAppointmentTime(java.sql.Time.valueOf("10:00:00"));
                appointment.setStatus("Scheduled");
                appointment.setReason("Regular checkup");
                
                int id = appointmentDAO.addAppointment(appointment);
                if (id > 0 && appointment.getAppointmentNumber() != null && appointment.getAppointmentNumber().startsWith("APT-")) {
                    System.out.println("✓ SUCCESS: Appointment added with ID: " + id + ", Number: " + appointment.getAppointmentNumber());
                    passedTests++;
                } else {
                    System.out.println("✗ FAILED: Appointment not added properly");
                }
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 6: BillDAO
        System.out.println("【TEST 6】 BillDAO - Add Bill");
        totalTests++;
        try {
            BillDAO billDAO = new BillDAO();
            
            // Get a patient ID
            PatientDAO patientDAO = new PatientDAO();
            List<Patient> patients = patientDAO.getAllPatients();
            
            if (patients.isEmpty()) {
                System.out.println("⚠ WARNING: Need existing patient to test bills");
            } else {
                Bill bill = new Bill();
                bill.setPatientId(patients.get(0).getPatientId());
                bill.setBillDate(new java.sql.Date(System.currentTimeMillis()));
                bill.setTotalAmount(1000.0);
                bill.setTaxAmount(100.0);
                bill.setDiscountAmount(50.0);
                bill.setNetAmount(1050.0);
                bill.setPaymentStatus("Pending");
                
                int id = billDAO.addBill(bill);
                if (id > 0) {
                    System.out.println("✓ SUCCESS: Bill added with ID: " + id);
                    passedTests++;
                } else {
                    System.out.println("✗ FAILED: Bill not added properly");
                }
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 7: UserDAO
        System.out.println("【TEST 7】 UserDAO - Get User by Username");
        totalTests++;
        try {
            UserDAO userDAO = new UserDAO();
            User user = userDAO.getUserByUsername("admin");
            
            if (user != null && user.getUsername().equals("admin")) {
                System.out.println("✓ SUCCESS: User found - " + user.getUsername() + " (ID: " + user.getUserId() + ")");
                passedTests++;
            } else {
                System.out.println("✗ FAILED: User not found");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 8: Read Operations
        System.out.println("【TEST 8】 PatientDAO - Get All Patients");
        totalTests++;
        try {
            PatientDAO patientDAO = new PatientDAO();
            List<Patient> patients = patientDAO.getAllPatients();
            
            if (patients != null && !patients.isEmpty()) {
                System.out.println("✓ SUCCESS: Retrieved " + patients.size() + " patients");
                passedTests++;
            } else {
                System.out.println("✗ FAILED: No patients retrieved");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 9: Search Operations
        System.out.println("【TEST 9】 PatientDAO - Search Patients");
        totalTests++;
        try {
            PatientDAO patientDAO = new PatientDAO();
            List<Patient> patients = patientDAO.searchPatients("Test");
            
            if (patients != null) {
                System.out.println("✓ SUCCESS: Search returned " + patients.size() + " results");
                passedTests++;
            } else {
                System.out.println("✗ FAILED: Search returned null");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Test 10: Connection Management
        System.out.println("【TEST 10】 DatabaseConnection - Multiple Operations");
        totalTests++;
        try {
            PatientDAO patientDAO = new PatientDAO();
            DoctorDAO doctorDAO = new DoctorDAO();
            
            // Perform multiple operations
            List<Patient> patients = patientDAO.getAllPatients();
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            
            if (patients != null && doctors != null) {
                System.out.println("✓ SUCCESS: Multiple DAO operations without connection errors");
                passedTests++;
            } else {
                System.out.println("✗ FAILED: Connection management issues");
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
        
        // Final Summary
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("                      TEST SUMMARY");
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("Total Tests:  " + totalTests);
        System.out.println("Passed:       " + passedTests + " ✓");
        System.out.println("Failed:       " + (totalTests - passedTests) + " ✗");
        System.out.println("Success Rate: " + (passedTests * 100 / totalTests) + "%");
        System.out.println("════════════════════════════════════════════════════════════════");
        
        if (passedTests == totalTests) {
            System.out.println("\n🎉 ALL TESTS PASSED! All DAOs working correctly! 🎉\n");
        } else {
            System.out.println("\n⚠ Some tests failed. Please check the errors above.\n");
        }
    }
}
