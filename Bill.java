import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Bill {
    private int billId;
    private String billNumber;
    private int patientId;
    private Date billDate;
    private double totalAmount;
    private double taxAmount;
    private double discountAmount;
    private double netAmount;
    private double paidAmount;
    private double balanceAmount;
    private String paymentStatus; // Unpaid, Partial, Paid
    private String paymentMethod; // Cash, Card, UPI, Insurance, Cheque, Online
    private String notes;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // For display purposes
    private String patientName;
    
    // Bill items
    private List<BillItem> billItems;
    
    // Payment Status Constants
    public static final String STATUS_UNPAID = "Unpaid";
    public static final String STATUS_PARTIAL = "Partial";
    public static final String STATUS_PAID = "Paid";
    
    // Payment Method Constants
    public static final String METHOD_CASH = "Cash";
    public static final String METHOD_CARD = "Card";
    public static final String METHOD_UPI = "UPI";
    public static final String METHOD_INSURANCE = "Insurance";
    public static final String METHOD_CHEQUE = "Cheque";
    public static final String METHOD_ONLINE = "Online";
    
    // Constructors
    public Bill() {
        this.paymentStatus = STATUS_UNPAID;
        this.paidAmount = 0.0;
        this.billItems = new ArrayList<>();
    }
    
    public Bill(int billId, String billNumber, int patientId, Date billDate,
               double totalAmount, double taxAmount, double discountAmount,
               double netAmount, double paidAmount, double balanceAmount,
               String paymentStatus, String paymentMethod, String notes) {
        this.billId = billId;
        this.billNumber = billNumber;
        this.patientId = patientId;
        this.billDate = billDate;
        this.totalAmount = totalAmount;
        this.taxAmount = taxAmount;
        this.discountAmount = discountAmount;
        this.netAmount = netAmount;
        this.paidAmount = paidAmount;
        this.balanceAmount = balanceAmount;
        this.paymentStatus = paymentStatus;
        this.paymentMethod = paymentMethod;
        this.notes = notes;
        this.billItems = new ArrayList<>();
    }
    
    // Business methods
    public void addBillItem(BillItem item) {
        if (billItems == null) {
            billItems = new ArrayList<>();
        }
        billItems.add(item);
    }
    
    public void calculateTotals() {
        totalAmount = 0.0;
        for (BillItem item : billItems) {
            totalAmount += item.getAmount();
        }
        netAmount = totalAmount + taxAmount - discountAmount;
        balanceAmount = netAmount - paidAmount;
    }
    
    public void makePayment(double amount) {
        paidAmount += amount;
        balanceAmount = netAmount - paidAmount;
        updatePaymentStatus();
    }
    
    public void updatePaymentStatus() {
        if (paidAmount <= 0) {
            paymentStatus = STATUS_UNPAID;
        } else if (paidAmount >= netAmount) {
            paymentStatus = STATUS_PAID;
        } else {
            paymentStatus = STATUS_PARTIAL;
        }
    }
    
    public boolean isPaid() {
        return STATUS_PAID.equals(paymentStatus);
    }
    
    public boolean isUnpaid() {
        return STATUS_UNPAID.equals(paymentStatus);
    }
    
    public boolean isPartiallyPaid() {
        return STATUS_PARTIAL.equals(paymentStatus);
    }
    
    // Getters and Setters
    public int getBillId() {
        return billId;
    }
    
    public void setBillId(int billId) {
        this.billId = billId;
    }
    
    public String getBillNumber() {
        return billNumber;
    }
    
    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }
    
    public int getPatientId() {
        return patientId;
    }
    
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }
    
    public Date getBillDate() {
        return billDate;
    }
    
    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public double getTaxAmount() {
        return taxAmount;
    }
    
    public void setTaxAmount(double taxAmount) {
        this.taxAmount = taxAmount;
    }
    
    public double getDiscountAmount() {
        return discountAmount;
    }
    
    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }
    
    public double getNetAmount() {
        return netAmount;
    }
    
    public void setNetAmount(double netAmount) {
        this.netAmount = netAmount;
    }
    
    public double getPaidAmount() {
        return paidAmount;
    }
    
    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }
    
    public double getBalanceAmount() {
        return balanceAmount;
    }
    
    public void setBalanceAmount(double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }
    
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public String getPatientName() {
        return patientName;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public List<BillItem> getBillItems() {
        return billItems;
    }
    
    public void setBillItems(List<BillItem> billItems) {
        this.billItems = billItems;
    }
    
    @Override
    public String toString() {
        return billNumber + " - " + patientName + " (₹" + netAmount + ")";
    }
}
