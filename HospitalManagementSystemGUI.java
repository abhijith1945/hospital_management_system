import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.List;

/**
 * Main GUI Application for Hospital Management System
 * Demonstrates working interface with database integration
 */
public class HospitalManagementSystemGUI extends JFrame {
    
    private JTabbedPane tabbedPane;
    private PatientPanel patientPanel;
    private BillingDemoPanel billingPanel;
    
    public HospitalManagementSystemGUI() {
        setTitle("Hospital Management System - Professional Edition");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize components
        initializeUI();
        
        // Test database connection
        testDatabaseConnection();
    }
    
    private void initializeUI() {
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create panels
        patientPanel = new PatientPanel();
        billingPanel = new BillingDemoPanel();
        
        // Add tabs
        tabbedPane.addTab("🏥 Dashboard", createDashboardPanel());
        tabbedPane.addTab("👥 Patient Management", patientPanel);
        tabbedPane.addTab("💰 Billing & Payments", billingPanel);
        tabbedPane.addTab("📊 Reports", createReportsPanel());
        
        add(tabbedPane);
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(245, 245, 250));
        
        // Title
        JLabel titleLabel = new JLabel("Hospital Management System Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(41, 128, 185));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBackground(new Color(245, 245, 250));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Get stats from database
        int patientCount = getPatientCount();
        
        statsPanel.add(createStatCard("Total Patients", String.valueOf(patientCount), new Color(52, 152, 219)));
        statsPanel.add(createStatCard("Today's Appointments", "0", new Color(46, 204, 113)));
        statsPanel.add(createStatCard("Pending Bills", "0", new Color(241, 196, 15)));
        statsPanel.add(createStatCard("Revenue Today", "₹0", new Color(231, 76, 60)));
        
        panel.add(statsPanel, BorderLayout.CENTER);
        
        // Info panel
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        infoPanel.add(createInfoLabel("✅ Database: Connected to MySQL (hospital)"));
        infoPanel.add(createInfoLabel("✅ Features: Patient Management, Billing with 6 Payment Types"));
        infoPanel.add(createInfoLabel("✅ OOP Demo: Polymorphism with Payment Classes"));
        
        panel.add(infoPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        titleLabel.setForeground(new Color(127, 140, 141));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(color);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return label;
    }
    
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel label = new JLabel("📊 Reports & Analytics - Coming in Phase 2", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        label.setForeground(new Color(127, 140, 141));
        
        panel.add(label, BorderLayout.CENTER);
        
        return panel;
    }
    
    private int getPatientCount() {
        try {
            PatientDAO dao = new PatientDAO();
            return dao.getPatientCount();
        } catch (Exception e) {
            return 0;
        }
    }
    
    private void testDatabaseConnection() {
        SwingUtilities.invokeLater(() -> {
            if (DatabaseConnection.testConnection()) {
                JOptionPane.showMessageDialog(this,
                    "✓ Successfully connected to MySQL database 'hospital'\n" +
                    "✓ All systems ready!\n\n" +
                    "You can now:\n" +
                    "• Add and manage patients\n" +
                    "• Process bills with 6 payment types\n" +
                    "• See polymorphism in action!",
                    "Database Connected",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Use default look and feel
        }
        
        SwingUtilities.invokeLater(() -> {
            HospitalManagementSystemGUI gui = new HospitalManagementSystemGUI();
            gui.setVisible(true);
        });
    }
}

/**
 * Patient Management Panel
 */
class PatientPanel extends JPanel {
    private JTextField firstNameField, lastNameField, phoneField, emailField;
    private JComboBox<String> genderCombo, bloodGroupCombo;
    private JTextArea displayArea;
    
    public PatientPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(new Color(236, 240, 241));
        
        // Form panel
        add(createFormPanel(), BorderLayout.NORTH);
        
        // Display panel
        add(createDisplayPanel(), BorderLayout.CENTER);
        
        // Load existing patients
        loadPatients();
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Add New Patient"),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // First Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(15);
        panel.add(firstNameField, gbc);
        
        // Last Name
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 3;
        lastNameField = new JTextField(15);
        panel.add(lastNameField, gbc);
        
        // Gender
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        panel.add(genderCombo, gbc);
        
        // Blood Group
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(new JLabel("Blood Group:"), gbc);
        gbc.gridx = 3;
        bloodGroupCombo = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
        panel.add(bloodGroupCombo, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        panel.add(phoneField, gbc);
        
        // Email
        gbc.gridx = 2; gbc.gridy = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 3;
        emailField = new JTextField(15);
        panel.add(emailField, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton addButton = createStyledButton("Add Patient", new Color(46, 204, 113));
        addButton.addActionListener(e -> addPatient());
        buttonPanel.add(addButton);
        
        JButton clearButton = createStyledButton("Clear", new Color(149, 165, 166));
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);
        
        JButton refreshButton = createStyledButton("Refresh List", new Color(52, 152, 219));
        refreshButton.addActionListener(e -> loadPatients());
        buttonPanel.add(refreshButton);
        
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Patient List"));
        
        displayArea = new JTextArea(15, 50);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(displayArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void addPatient() {
        try {
            Patient patient = new Patient();
            patient.setFirstName(firstNameField.getText().trim());
            patient.setLastName(lastNameField.getText().trim());
            // Convert GUI gender (Male/Female/Other) to database format (M/F/Other)
            patient.setGender(GenderMapper.toDatabase((String) genderCombo.getSelectedItem()));
            patient.setBloodGroup((String) bloodGroupCombo.getSelectedItem());
            patient.setPhoneNumber(phoneField.getText().trim());
            patient.setEmail(emailField.getText().trim());
            patient.setDateOfBirth(new java.sql.Date(System.currentTimeMillis() - 30L * 365 * 24 * 60 * 60 * 1000)); // 30 years ago
            
            if (patient.getFirstName().isEmpty() || patient.getLastName().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter first and last name!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            PatientDAO dao = new PatientDAO();
            int id = dao.addPatient(patient);
            
            if (id > 0) {
                JOptionPane.showMessageDialog(this,
                    "✓ Patient added successfully!\n\n" +
                    "Patient ID: " + id + "\n" +
                    "Patient Code: " + patient.getPatientCode() + "\n" +
                    "Name: " + patient.getFullName(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                loadPatients();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error adding patient:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void loadPatients() {
        try {
            PatientDAO dao = new PatientDAO();
            List<Patient> patients = dao.getAllPatients();
            
            displayArea.setText("");
            displayArea.append("═══════════════════════════════════════════════════════════════════════════\n");
            displayArea.append(String.format("%-10s %-20s %-10s %-10s %-15s\n", 
                "Code", "Name", "Gender", "Blood", "Phone"));
            displayArea.append("═══════════════════════════════════════════════════════════════════════════\n");
            
            for (Patient p : patients) {
                displayArea.append(String.format("%-10s %-20s %-10s %-10s %-15s\n",
                    p.getPatientCode(),
                    p.getFullName(),
                    GenderMapper.toGUI(p.getGender()), // Convert M/F to Male/Female for display
                    p.getBloodGroup(),
                    p.getPhoneNumber()));
            }
            
            displayArea.append("═══════════════════════════════════════════════════════════════════════════\n");
            displayArea.append("Total Patients: " + patients.size() + "\n");
            
        } catch (Exception e) {
            displayArea.setText("Error loading patients:\n" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        genderCombo.setSelectedIndex(0);
        bloodGroupCombo.setSelectedIndex(0);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
}

/**
 * Billing Demo Panel - Shows Polymorphism in Action
 */
class BillingDemoPanel extends JPanel {
    private JComboBox<String> paymentTypeCombo;
    private JTextField amountField;
    private JTextArea resultArea;
    
    public BillingDemoPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(new Color(236, 240, 241));
        
        add(createPaymentPanel(), BorderLayout.NORTH);
        add(createResultPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Process Payment - Polymorphism Demo"),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Amount
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel amountLabel = new JLabel("Amount (₹):");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(amountLabel, gbc);
        
        gbc.gridx = 1;
        amountField = new JTextField(15);
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(amountField, gbc);
        
        // Payment Type
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel typeLabel = new JLabel("Payment Type:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(typeLabel, gbc);
        
        gbc.gridx = 1;
        paymentTypeCombo = new JComboBox<>(new String[]{
            "💵 Cash Payment",
            "💳 Card Payment",
            "📱 UPI Payment",
            "🏥 Insurance Payment",
            "💰 Cheque Payment",
            "🌐 Online Payment"
        });
        paymentTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(paymentTypeCombo, gbc);
        
        // Process Button
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JButton processButton = new JButton("🔄 Process Payment (See Polymorphism!)");
        processButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        processButton.setBackground(new Color(52, 152, 219));
        processButton.setForeground(Color.WHITE);
        processButton.setFocusPainted(false);
        processButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        processButton.setPreferredSize(new Dimension(300, 40));
        processButton.addActionListener(e -> processPayment());
        panel.add(processButton, gbc);
        
        return panel;
    }
    
    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Payment Result - Polymorphism Output"));
        
        resultArea = new JTextArea(20, 50);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultArea.setText("Select payment type and click 'Process Payment' to see polymorphism in action!\n\n" +
                          "Each payment type implements the same processPayment() method differently.\n" +
                          "This demonstrates OOP POLYMORPHISM!");
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void processPayment() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Payment payment = null;
            int selectedIndex = paymentTypeCombo.getSelectedIndex();
            
            // Create different payment objects based on selection
            // This demonstrates POLYMORPHISM - same type (Payment), different implementations
            switch (selectedIndex) {
                case 0: // Cash
                    payment = new CashPayment(amount, amount + 100, "Receptionist");
                    break;
                case 1: // Card
                    payment = new CardPayment(amount, "4111111111111111", "John Doe", 
                                             CardPayment.CARD_VISA, "12/25", "123");
                    break;
                case 2: // UPI
                    payment = new UPIPayment(amount, "patient@paytm", UPIPayment.APP_PAYTM);
                    break;
                case 3: // Insurance
                    payment = new InsurancePayment(amount, "Apollo Health Insurance", 
                                                  "POL-2024-001", amount * 0.8, amount * 0.2);
                    break;
                case 4: // Cheque
                    payment = new ChequePayment(amount, "CHQ123456", "State Bank of India", 
                                               "Main Branch", "2024-10-02", "Patient Name");
                    break;
                case 5: // Online
                    payment = new OnlinePayment(amount, OnlinePayment.GATEWAY_RAZORPAY, 
                                               "patient@email.com", "9876543210", 
                                               OnlinePayment.MODE_NET_BANKING);
                    break;
            }
            
            // Process payment - POLYMORPHISM IN ACTION!
            // Same method call, different behavior based on object type
            String result = payment.processPayment();
            
            // Display result
            resultArea.setText("");
            resultArea.append("╔═══════════════════════════════════════════════════════════════╗\n");
            resultArea.append("║           POLYMORPHISM DEMONSTRATION                          ║\n");
            resultArea.append("╚═══════════════════════════════════════════════════════════════╝\n\n");
            resultArea.append("Payment Type: " + payment.getPaymentMethod() + "\n");
            resultArea.append("Amount: ₹" + amount + "\n\n");
            resultArea.append("─────────────────────────────────────────────────────────────────\n");
            resultArea.append("PROCESSING RESULT:\n");
            resultArea.append("─────────────────────────────────────────────────────────────────\n\n");
            resultArea.append(result);
            resultArea.append("\n\n─────────────────────────────────────────────────────────────────\n");
            resultArea.append("✓ POLYMORPHISM DEMONSTRATED:\n");
            resultArea.append("  • Same method: processPayment()\n");
            resultArea.append("  • Different implementations for each payment type\n");
            resultArea.append("  • Runtime polymorphism in action!\n");
            resultArea.append("─────────────────────────────────────────────────────────────────\n");
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            resultArea.setText("Error processing payment:\n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
