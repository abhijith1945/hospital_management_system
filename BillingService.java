import java.sql.Date;
import java.util.List;

/**
 * Service layer for Billing operations
 */
public class BillingService {
    private BillDAO billDAO;
    private PatientDAO patientDAO;
    
    public BillingService() {
        this.billDAO = new BillDAO();
        this.patientDAO = new PatientDAO();
    }
    
    /**
     * Create a new bill with validation
     */
    public int createBill(Bill bill) throws Exception {
        // Validate required fields
        if (bill.getPatientId() == 0) {
            throw new Exception("Patient is required");
        }
        if (bill.getTotalAmount() <= 0) {
            throw new Exception("Total amount must be greater than 0");
        }
        
        // Validate patient exists
        Patient patient = patientDAO.getPatientById(bill.getPatientId());
        if (patient == null) {
            throw new Exception("Patient not found");
        }
        
        // Set bill date if not provided
        if (bill.getBillDate() == null) {
            bill.setBillDate(new Date(System.currentTimeMillis()));
        }
        
        // Calculate amounts
        calculateBillAmounts(bill);
        
        // Set default payment status
        if (bill.getPaymentStatus() == null || bill.getPaymentStatus().isEmpty()) {
            bill.setPaymentStatus(Bill.STATUS_UNPAID);
        }
        
        return billDAO.addBill(bill);
    }
    
    /**
     * Process payment for a bill
     */
    public boolean processPayment(int billId, double amount, String paymentMethod, 
                                  Payment paymentProcessor) throws Exception {
        // Validate
        if (amount <= 0) {
            throw new Exception("Payment amount must be greater than 0");
        }
        
        Bill bill = billDAO.getBillById(billId);
        if (bill == null) {
            throw new Exception("Bill not found");
        }
        
        if (amount > bill.getBalanceAmount()) {
            throw new Exception("Payment amount exceeds balance amount");
        }
        
        // Process payment using polymorphism
        String paymentResult = paymentProcessor.processPayment();
        
        // Update bill
        boolean updated = billDAO.makePayment(billId, amount, paymentMethod);
        
        if (updated) {
            System.out.println("Payment processed successfully:");
            System.out.println(paymentResult);
        }
        
        return updated;
    }
    
    /**
     * Get bill by ID
     */
    public Bill getBillById(int billId) throws Exception {
        Bill bill = billDAO.getBillById(billId);
        if (bill == null) {
            throw new Exception("Bill not found with ID: " + billId);
        }
        return bill;
    }
    
    /**
     * Get patient's bills
     */
    public List<Bill> getPatientBills(int patientId) throws Exception {
        return billDAO.getBillsByPatient(patientId);
    }
    
    /**
     * Get pending bills
     */
    public List<Bill> getPendingBills() throws Exception {
        return billDAO.getPendingBills();
    }
    
    /**
     * Update bill
     */
    public boolean updateBill(Bill bill) throws Exception {
        if (bill.getBillId() == 0) {
            throw new Exception("Bill ID is required");
        }
        
        Bill existing = billDAO.getBillById(bill.getBillId());
        if (existing == null) {
            throw new Exception("Bill not found");
        }
        
        // Recalculate amounts
        calculateBillAmounts(bill);
        
        return billDAO.updateBill(bill);
    }
    
    /**
     * Calculate bill amounts
     */
    private void calculateBillAmounts(Bill bill) {
        // Calculate net amount after tax and discount
        double netAmount = bill.getTotalAmount();
        
        // Add tax
        if (bill.getTaxAmount() > 0) {
            netAmount += bill.getTaxAmount();
        }
        
        // Subtract discount
        if (bill.getDiscountAmount() > 0) {
            netAmount -= bill.getDiscountAmount();
        }
        
        bill.setNetAmount(netAmount);
        
        // Calculate balance
        double balance = netAmount - bill.getPaidAmount();
        bill.setBalanceAmount(balance);
        
        // Update payment status
        if (bill.getPaidAmount() == 0) {
            bill.setPaymentStatus(Bill.STATUS_UNPAID);
        } else if (balance > 0) {
            bill.setPaymentStatus(Bill.STATUS_PARTIAL);
        } else {
            bill.setPaymentStatus(Bill.STATUS_PAID);
        }
    }
    
    /**
     * Get total revenue
     */
    public double getTotalRevenue() throws Exception {
        double total = 0.0;
        List<Bill> bills = billDAO.getPendingBills();
        for (Bill bill : bills) {
            total += bill.getPaidAmount();
        }
        return total;
    }
}
