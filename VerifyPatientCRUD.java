import java.sql.*;

/**
 * Quick verification script to test patient CRUD operations
 */
public class VerifyPatientCRUD {
    public static void main(String[] args) {
        System.out.println("=== PATIENT CRUD VERIFICATION ===\n");
        
        // Create test patient
        Patient testPatient = new Patient();
        testPatient.setFirstName("Test");
        testPatient.setLastName("Patient");
        testPatient.setDateOfBirth(Date.valueOf("1990-01-01"));
        testPatient.setGender("M"); // Gender is ENUM in database, use 'M' or 'F'
        testPatient.setBloodGroup("O+");
        testPatient.setPhoneNumber("1234567890");
        testPatient.setEmail("test@example.com");
        testPatient.setAddress("123 Main St");
        testPatient.setActive(true);
        
        PatientDAO patientDAO = new PatientDAO();
        
        // Test 1: Add Patient
        System.out.println("Test 1: Adding patient...");
        int patientId = patientDAO.addPatient(testPatient);
        if (patientId > 0) {
            System.out.println("✓ SUCCESS: Patient added with ID: " + patientId);
            System.out.println("  Patient Code: " + testPatient.getPatientCode());
        } else {
            System.out.println("✗ FAILED: Could not add patient");
            return;
        }
        
        System.out.println();
        
        // Test 2: Get All Patients
        System.out.println("Test 2: Retrieving all active patients...");
        var patients = patientDAO.getAllPatients();
        System.out.println("✓ Retrieved " + patients.size() + " active patients");
        
        // Check if our test patient is in the list
        boolean found = false;
        for (Patient p : patients) {
            if (p.getPatientId() == patientId) {
                found = true;
                System.out.println("✓ SUCCESS: Test patient found in list!");
                System.out.println("  ID: " + p.getPatientId());
                System.out.println("  Name: " + p.getFullName());
                System.out.println("  Code: " + p.getPatientCode());
                System.out.println("  Phone: " + p.getPhoneNumber());
                System.out.println("  Is Active: " + p.isActive());
                break;
            }
        }
        
        if (!found) {
            System.out.println("✗ FAILED: Test patient NOT found in list!");
        }
        
        System.out.println();
        
        // Test 3: Search Patient
        System.out.println("Test 3: Searching for patient by name...");
        var searchResults = patientDAO.searchPatients("Test");
        System.out.println("✓ Found " + searchResults.size() + " matching patients");
        
        if (searchResults.size() > 0) {
            System.out.println("✓ SUCCESS: Search functionality working!");
        }
        
        System.out.println();
        
        // Test 4: Get Patient by ID
        System.out.println("Test 4: Retrieving patient by ID...");
        Patient retrieved = patientDAO.getPatientById(patientId);
        if (retrieved != null && retrieved.getPatientId() == patientId) {
            System.out.println("✓ SUCCESS: Patient retrieved by ID!");
            System.out.println("  Name: " + retrieved.getFullName());
        } else {
            System.out.println("✗ FAILED: Could not retrieve patient by ID");
        }
        
        System.out.println();
        
        // Test 5: Update Patient
        System.out.println("Test 5: Updating patient...");
        testPatient.setPhoneNumber("9876543210");
        boolean updated = patientDAO.updatePatient(testPatient);
        if (updated) {
            System.out.println("✓ SUCCESS: Patient updated!");
            
            // Verify update
            Patient updatedPatient = patientDAO.getPatientById(patientId);
            if (updatedPatient != null && "9876543210".equals(updatedPatient.getPhoneNumber())) {
                System.out.println("✓ SUCCESS: Update verified - Phone: " + updatedPatient.getPhoneNumber());
            }
        } else {
            System.out.println("✗ FAILED: Could not update patient");
        }
        
        System.out.println();
        
        // Test 6: Delete Patient (Soft Delete)
        System.out.println("Test 6: Soft deleting patient...");
        boolean deleted = patientDAO.deletePatient(patientId);
        if (deleted) {
            System.out.println("✓ SUCCESS: Patient soft deleted!");
            
            // Verify patient is not in active list
            var activePatients = patientDAO.getAllPatients();
            boolean stillActive = false;
            for (Patient p : activePatients) {
                if (p.getPatientId() == patientId) {
                    stillActive = true;
                    break;
                }
            }
            
            if (!stillActive) {
                System.out.println("✓ SUCCESS: Patient no longer in active list!");
            } else {
                System.out.println("✗ FAILED: Patient still in active list!");
            }
        } else {
            System.out.println("✗ FAILED: Could not delete patient");
        }
        
        System.out.println();
        System.out.println("=== VERIFICATION COMPLETE ===");
    }
}
