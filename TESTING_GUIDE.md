# Hospital Management System - Testing Guide

## 🧪 Testing Documentation

### Test Environment Setup

**Prerequisites:**
- Java JDK 8+ installed
- MySQL database running
- MySQL Connector JAR in classpath
- HMS application compiled successfully

---

## 📋 Test Plan Overview

### Testing Phases
1. **Unit Testing**: Individual components
2. **Integration Testing**: Module interactions
3. **System Testing**: Complete workflow
4. **User Acceptance Testing**: Real-world scenarios

---

## 🎯 Test Case Categories

### 1. Authentication & Authorization Testing

#### Test Case 1.1: Valid Login
**Objective**: Verify successful login with correct credentials

**Steps**:
1. Launch application
2. Enter username: `admin`
3. Enter password: `admin123`
4. Click "LOGIN"

**Expected Result**:
- ✅ Success message displayed
- ✅ Dashboard panel shown
- ✅ Session created

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 1.2: Invalid Login
**Objective**: Verify system rejects invalid credentials

**Steps**:
1. Launch application
2. Enter username: `wronguser`
3. Enter password: `wrongpass`
4. Click "LOGIN"

**Expected Result**:
- ✅ Error message displayed
- ✅ User remains on login screen
- ✅ Password field cleared

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 1.3: Empty Fields Validation
**Objective**: Verify validation for empty fields

**Steps**:
1. Leave username blank
2. Leave password blank
3. Click "LOGIN"

**Expected Result**:
- ✅ Validation error message
- ✅ Login not processed

**Status**: [ ] Pass [ ] Fail

---

### 2. Patient Management Testing

#### Test Case 2.1: Add New Patient
**Objective**: Successfully register a new patient

**Test Data**:
- First Name: John
- Last Name: Doe
- DOB: 1990-05-15
- Gender: M
- Phone: 9876543210
- Email: john.doe@email.com
- Blood Group: O+
- Address: 123 Main Street

**Steps**:
1. Navigate to Patient Management
2. Fill all fields with test data
3. Click "Add Patient"

**Expected Result**:
- ✅ Success message displayed
- ✅ Patient added to database
- ✅ Patient appears in table
- ✅ Form cleared after submission

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 2.2: Phone Number Validation
**Objective**: Verify phone number format validation

**Test Data**:
- Phone: 123 (invalid - too short)
- Phone: abcd1234 (invalid - contains letters)
- Phone: 9876543210 (valid)

**Steps**:
1. Try adding patient with invalid phone
2. Try adding patient with valid phone

**Expected Result**:
- ✅ Invalid phone rejected with error message
- ✅ Valid phone accepted

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 2.3: Email Validation
**Objective**: Verify email format validation

**Test Data**:
- Email: notanemail (invalid)
- Email: test@domain (invalid - no TLD)
- Email: test@domain.com (valid)

**Steps**:
1. Try invalid email formats
2. Try valid email format

**Expected Result**:
- ✅ Invalid emails rejected
- ✅ Valid email accepted

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 2.4: Search Patient
**Objective**: Search for existing patient

**Steps**:
1. Add a test patient (ID: 1, Name: John Doe)
2. Enter patient ID "1" in search
3. Click search

**Expected Result**:
- ✅ Patient details displayed
- ✅ Correct information shown

**Status**: [ ] Pass [ ] Fail

---

### 3. Doctor Management Testing

#### Test Case 3.1: Add New Doctor
**Objective**: Register a new doctor

**Test Data**:
- First Name: Sarah
- Last Name: Smith
- Specialization: Cardiology
- Qualification: MD
- Phone: 9988776655
- Email: dr.smith@hospital.com
- Fee: 500
- Department: Cardiology

**Steps**:
1. Navigate to Doctor Management
2. Fill all fields
3. Click "Add Doctor"

**Expected Result**:
- ✅ Doctor added successfully
- ✅ Appears in doctor table
- ✅ Form cleared

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 3.2: Doctor Specialization Dropdown
**Objective**: Verify specialization dropdown works

**Steps**:
1. Open Doctor Management
2. Click Specialization dropdown
3. Verify options available

**Expected Result**:
- ✅ Dropdown opens
- ✅ All specializations listed:
  - Cardiology
  - Neurology
  - Orthopedics
  - Pediatrics
  - General

**Status**: [ ] Pass [ ] Fail

---

### 4. Appointment Scheduling Testing

#### Test Case 4.1: Book Valid Appointment
**Objective**: Schedule a new appointment

**Prerequisites**:
- Patient ID 1 exists
- Doctor ID 1 exists

**Test Data**:
- Patient ID: 1
- Doctor ID: 1
- Date: (tomorrow's date in YYYY-MM-DD)
- Time: 10:00
- Type: New Visit
- Status: Scheduled
- Notes: First consultation

**Steps**:
1. Navigate to Appointments
2. Fill appointment form
3. Click "Book Appointment"

**Expected Result**:
- ✅ Appointment booked successfully
- ✅ Appears in appointment table
- ✅ Confirmation message displayed

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 4.2: Past Date Validation
**Objective**: Prevent booking appointments in the past

**Test Data**:
- Date: 2020-01-01 (past date)

**Steps**:
1. Try to book appointment with past date
2. Click "Book Appointment"

**Expected Result**:
- ✅ Error message: "Cannot book appointments in the past"
- ✅ Appointment not created

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 4.3: Invalid Patient ID
**Objective**: Verify patient existence check

**Test Data**:
- Patient ID: 99999 (non-existent)

**Steps**:
1. Enter non-existent patient ID
2. Try to book appointment

**Expected Result**:
- ✅ Error: "Patient not found"
- ✅ Appointment not created

**Status**: [ ] Pass [ ] Fail

---

### 5. Billing System Testing

#### Test Case 5.1: Cash Payment
**Objective**: Process cash payment

**Test Data**:
- Payment Method: Cash Payment
- Bill ID: 1
- Amount: 500

**Steps**:
1. Navigate to Billing
2. Select "Cash Payment"
3. Enter bill details
4. Click "Process Payment"

**Expected Result**:
- ✅ Payment processed successfully
- ✅ Receipt displayed
- ✅ Transaction recorded

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 5.2: UPI Payment
**Objective**: Process UPI payment

**Test Data**:
- Payment Method: UPI Payment
- Bill ID: 2
- Amount: 1000
- UPI ID: test@upi

**Steps**:
1. Select "UPI Payment"
2. Enter UPI details
3. Process payment

**Expected Result**:
- ✅ UPI payment processed
- ✅ UPI ID validated
- ✅ Transaction successful

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 5.3: Card Payment
**Objective**: Process card payment

**Test Data**:
- Payment Method: Card Payment
- Bill ID: 3
- Amount: 750
- Card Number: 1234-5678-9012-3456

**Steps**:
1. Select "Card Payment"
2. Enter card details
3. Process payment

**Expected Result**:
- ✅ Card payment processed
- ✅ Card number formatted correctly
- ✅ Payment successful

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 5.4: Polymorphism Verification
**Objective**: Verify payment polymorphism implementation

**Steps**:
1. Process payments using all 6 payment types:
   - Cash, Card, UPI, Insurance, Cheque, Online
2. Verify each uses correct Payment subclass

**Expected Result**:
- ✅ All payment types work
- ✅ Correct subclass instantiated for each
- ✅ processPayment() method works polymorphically

**Status**: [ ] Pass [ ] Fail

---

### 6. Inventory Management Testing

#### Test Case 6.1: Add New Medicine
**Objective**: Add medicine to inventory

**Test Data**:
- Medicine Name: Paracetamol
- Generic Name: Acetaminophen
- Category: Painkiller
- Unit Price: 5.50
- Stock Quantity: 500
- Reorder Level: 100

**Steps**:
1. Navigate to Inventory
2. Fill medicine form
3. Click "Add Medicine"

**Expected Result**:
- ✅ Medicine added to inventory
- ✅ Appears in table
- ✅ Stock level normal (not red)

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 6.2: Low Stock Alert
**Objective**: Verify low stock detection

**Test Data**:
- Medicine with Stock: 50
- Reorder Level: 100

**Steps**:
1. Add medicine with stock below reorder level
2. Check table row color
3. Click "Show Low Stock Alert"

**Expected Result**:
- ✅ Row displayed in RED
- ✅ Medicine appears in low stock alert
- ✅ Alert dialog shows medicine details

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 6.3: Stock Update
**Objective**: Update medicine stock quantity

**Steps**:
1. Select medicine from table
2. Update stock quantity
3. Save changes

**Expected Result**:
- ✅ Stock updated successfully
- ✅ Table reflects new quantity
- ✅ Color changes if crosses reorder threshold

**Status**: [ ] Pass [ ] Fail

---

### 7. Reports & Analytics Testing

#### Test Case 7.1: Generate Dashboard Summary
**Objective**: Generate summary report

**Steps**:
1. Navigate to Reports
2. Select "Dashboard Summary"
3. Click "Generate Report"

**Expected Result**:
- ✅ Report generated
- ✅ Shows patient count
- ✅ Shows financial overview
- ✅ Shows inventory stats
- ✅ Shows appointment stats

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 7.2: Export to CSV
**Objective**: Export report to CSV file

**Steps**:
1. Generate any report
2. Click "Export to CSV"
3. Choose save location
4. Save file

**Expected Result**:
- ✅ File dialog opens
- ✅ CSV file created
- ✅ Contains report data
- ✅ Success message shown

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 7.3: Print Report
**Objective**: Print generated report

**Steps**:
1. Generate any report
2. Click "Print Report"
3. Verify print dialog

**Expected Result**:
- ✅ Print dialog opens
- ✅ Report content ready to print
- ✅ Print or cancel works correctly

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 7.4: All Report Types
**Objective**: Verify all 7 report types generate correctly

**Report Types to Test**:
1. Dashboard Summary
2. Patient Statistics
3. Financial Report
4. Inventory Report
5. Appointment Analytics
6. Doctor Performance
7. Detailed System Report

**Steps**:
1. Generate each report type
2. Verify content is relevant
3. Check for errors

**Expected Result**:
- ✅ All reports generate without errors
- ✅ Data is formatted correctly
- ✅ Statistics are calculated properly

**Status**: [ ] Pass [ ] Fail

---

### 8. Database Integration Testing

#### Test Case 8.1: Database Connection
**Objective**: Verify database connectivity

**Steps**:
1. Ensure MySQL is running
2. Launch application
3. Perform any database operation

**Expected Result**:
- ✅ Connection established
- ✅ No connection errors
- ✅ Operations execute successfully

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 8.2: DAO Layer
**Objective**: Test all DAO methods

**DAOs to Test**:
- PatientDAO (create, read, update, delete, search)
- DoctorDAO
- AppointmentDAO
- BillDAO
- MedicineDAO
- UserDAO

**Steps**:
1. Test each DAO's CRUD operations
2. Verify database reflects changes
3. Check error handling

**Expected Result**:
- ✅ All CRUD operations work
- ✅ Data persists correctly
- ✅ Exceptions handled gracefully

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 8.3: Demo Mode Fallback
**Objective**: Verify demo mode when database unavailable

**Steps**:
1. Stop MySQL service
2. Launch application
3. Try to use features

**Expected Result**:
- ✅ Application runs in demo mode
- ✅ Sample data displayed
- ✅ No crashes
- ✅ User notified of demo mode

**Status**: [ ] Pass [ ] Fail

---

### 9. UI/UX Testing

#### Test Case 9.1: Navigation Flow
**Objective**: Test navigation between panels

**Steps**:
1. Login successfully
2. Navigate to each module from dashboard
3. Return to dashboard from each module
4. Logout

**Expected Result**:
- ✅ All navigation buttons work
- ✅ Panels switch correctly
- ✅ No UI freezing
- ✅ Logout returns to login screen

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 9.2: Form Validation
**Objective**: Test all form validations

**Forms to Test**:
- Patient Registration
- Doctor Registration
- Appointment Booking
- Billing
- Inventory

**Steps**:
1. Try submitting empty forms
2. Try invalid data formats
3. Try boundary values

**Expected Result**:
- ✅ Empty forms show validation errors
- ✅ Invalid data rejected
- ✅ Clear error messages displayed
- ✅ Valid data accepted

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 9.3: Table Display
**Objective**: Verify data tables display correctly

**Steps**:
1. Add data to system
2. View tables in each module
3. Check sorting, scrolling

**Expected Result**:
- ✅ Tables display all columns
- ✅ Data rows visible
- ✅ Scroll bars work
- ✅ Column headers clear

**Status**: [ ] Pass [ ] Fail

---

### 10. Performance Testing

#### Test Case 10.1: Response Time
**Objective**: Measure system response times

**Operations to Test**:
- Login: < 2 seconds
- Add Patient: < 3 seconds
- Search: < 2 seconds
- Generate Report: < 5 seconds

**Steps**:
1. Time each operation
2. Record results

**Expected Result**:
- ✅ All operations within acceptable time
- ✅ No significant delays
- ✅ UI remains responsive

**Status**: [ ] Pass [ ] Fail

---

#### Test Case 10.2: Large Dataset Handling
**Objective**: Test with large amounts of data

**Test Data**:
- 100+ patients
- 50+ doctors
- 200+ appointments

**Steps**:
1. Add large dataset
2. Perform operations
3. Check table performance

**Expected Result**:
- ✅ System handles large data
- ✅ Tables load efficiently
- ✅ Search works quickly
- ✅ No memory issues

**Status**: [ ] Pass [ ] Fail

---

## 📊 Test Summary Template

### Test Execution Summary

**Date**: __________  
**Tester**: __________  
**Version**: 1.0

| Module | Total Tests | Passed | Failed | Pass Rate |
|--------|-------------|--------|--------|-----------|
| Authentication | | | | |
| Patient Management | | | | |
| Doctor Management | | | | |
| Appointments | | | | |
| Billing | | | | |
| Inventory | | | | |
| Reports | | | | |
| Database | | | | |
| UI/UX | | | | |
| Performance | | | | |
| **TOTAL** | | | | |

---

## 🐛 Bug Report Template

**Bug ID**: _______  
**Date Found**: _______  
**Severity**: [ ] Critical [ ] High [ ] Medium [ ] Low

**Module**: _______________________

**Description**:
_______________________

**Steps to Reproduce**:
1. 
2. 
3. 

**Expected Result**:
_______________________

**Actual Result**:
_______________________

**Screenshots**: (if applicable)

**Status**: [ ] Open [ ] In Progress [ ] Fixed [ ] Closed

---

## ✅ Test Checklist

### Pre-Testing
- [ ] Java JDK installed and verified
- [ ] MySQL database running
- [ ] MySQL Connector JAR available
- [ ] Application compiles without errors
- [ ] Test data prepared

### During Testing
- [ ] Follow test cases systematically
- [ ] Document all results
- [ ] Take screenshots of failures
- [ ] Note any unexpected behavior
- [ ] Test both positive and negative scenarios

### Post-Testing
- [ ] All test cases executed
- [ ] Results documented
- [ ] Bugs reported
- [ ] Summary report created
- [ ] Sign-off obtained

---

## 🎓 Testing Best Practices

1. **Test Early and Often**: Don't wait until all features are complete
2. **Use Realistic Data**: Test with data similar to production
3. **Document Everything**: Record all test results
4. **Retest After Fixes**: Verify bug fixes don't create new issues
5. **Test Edge Cases**: Try boundary values and unusual inputs
6. **Check Error Messages**: Ensure user-friendly error messages
7. **Performance Matters**: Monitor system responsiveness
8. **Cross-Platform**: Test on different operating systems if possible

---

**End of Testing Guide**

*For questions or issues during testing, contact the development team*
