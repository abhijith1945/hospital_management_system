import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

/**
 * Patient Management Panel - Working Implementation
 */
class PatientManagementPanel extends JPanel {
    private HospitalGUI parentFrame;
    private PatientService patientService;
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JTextField searchField, firstNameField, lastNameField, phoneField, emailField, dobField, addressField;
    private JComboBox<String> genderCombo, bloodGroupCombo;
    
    public PatientManagementPanel(HospitalGUI parent) {
        this.parentFrame = parent;
        this.patientService = new PatientService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(236, 240, 241));
        
        initializeUI();
        loadPatients();
    }
    
    private void initializeUI() {
        // Top Panel with Title
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(41, 128, 185));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("👥 Patient Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        JButton backButton = new JButton("← Dashboard");
        backButton.setBackground(new Color(52, 73, 94));
        backButton.setForeground(Color.WHITE);
        backButton.setOpaque(true);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> parentFrame.showPanel("DASHBOARD"));
        topPanel.add(backButton, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Left Panel - Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Patient Information"));
        formPanel.setPreferredSize(new Dimension(380, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        int row = 0;
        
        // First Name
        gbc.gridx = 0; gbc.gridy = row;
        JLabel firstNameLabel = new JLabel("First Name:");
        firstNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(firstNameLabel, gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(15);
        formPanel.add(firstNameField, gbc);
        row++;
        
        // Last Name
        gbc.gridx = 0; gbc.gridy = row;
        JLabel lastNameLabel = new JLabel("Last Name:");
        lastNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(lastNameLabel, gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(15);
        formPanel.add(lastNameField, gbc);
        row++;
        
        // Gender
        gbc.gridx = 0; gbc.gridy = row;
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(genderLabel, gbc);
        gbc.gridx = 1;
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        formPanel.add(genderCombo, gbc);
        row++;
        
        // Blood Group
        gbc.gridx = 0; gbc.gridy = row;
        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        bloodGroupLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(bloodGroupLabel, gbc);
        gbc.gridx = 1;
        bloodGroupCombo = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
        formPanel.add(bloodGroupCombo, gbc);
        row++;
        
        // Phone
        gbc.gridx = 0; gbc.gridy = row;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(phoneLabel, gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        formPanel.add(phoneField, gbc);
        row++;
        
        // Email
        gbc.gridx = 0; gbc.gridy = row;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(emailLabel, gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        formPanel.add(emailField, gbc);
        row++;
        
        // Date of Birth
        gbc.gridx = 0; gbc.gridy = row;
        JLabel dobLabel = new JLabel("DOB (YYYY-MM-DD):");
        dobLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(dobLabel, gbc);
        gbc.gridx = 1;
        dobField = new JTextField(15);
        dobField.setToolTipText("Enter date in format: YYYY-MM-DD (e.g., 1990-05-15)");
        formPanel.add(dobField, gbc);
        row++;
        
        // Address
        gbc.gridx = 0; gbc.gridy = row;
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(addressLabel, gbc);
        gbc.gridx = 1;
        addressField = new JTextField(15);
        formPanel.add(addressField, gbc);
        row++;
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton addButton = new JButton("Add Patient");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setOpaque(true);
        addButton.setBorderPainted(false);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> addPatient());
        buttonPanel.add(addButton);
        
        JButton deleteButton = new JButton("Delete Patient");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setOpaque(true);
        deleteButton.setBorderPainted(false);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(e -> deletePatient());
        buttonPanel.add(deleteButton);
        
        JButton clearButton = new JButton("Clear");
        clearButton.setBackground(new Color(149, 165, 166));
        clearButton.setForeground(Color.WHITE);
        clearButton.setOpaque(true);
        clearButton.setBorderPainted(false);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        add(formPanel, BorderLayout.WEST);
        
        // Center Panel - Table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Patient List"));
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        
        JButton searchButton = new JButton("🔍 Search");
        searchButton.setBackground(new Color(52, 152, 219));
        searchButton.setForeground(Color.WHITE);
        searchButton.setOpaque(true);
        searchButton.setBorderPainted(false);
        searchButton.setFocusPainted(false);
        searchButton.addActionListener(e -> searchPatients());
        searchPanel.add(searchButton);
        
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Name", "Gender", "Blood Group", "Phone", "Email", "DOB"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        patientTable = new JTable(tableModel);
        patientTable.setRowHeight(25);
        patientTable.getTableHeader().setBackground(new Color(41, 128, 185));
        patientTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        add(tablePanel, BorderLayout.CENTER);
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
            
            // Parse and set Date of Birth
            String dobText = dobField.getText().trim();
            if (dobText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Date of Birth!", "Missing DOB", JOptionPane.WARNING_MESSAGE);
                return;
            }
            patient.setDateOfBirth(java.sql.Date.valueOf(dobText));
            
            // Set Address
            String address = addressField.getText().trim();
            if (address.isEmpty()) {
                address = "Not Provided";
            }
            patient.setAddress(address);
            
            int id = patientService.registerPatient(patient);
            patient.setPatientId(id);
            
            JOptionPane.showMessageDialog(this, 
                "✓ Patient added successfully!\n\nPatient ID: " + id + 
                "\nName: " + patient.getFirstName() + " " + patient.getLastName(),
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
            clearForm();
            loadPatients();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadPatients() {
        tableModel.setRowCount(0);
        try {
            List<Patient> patients = patientService.getAllPatients();
            for (Patient p : patients) {
                tableModel.addRow(new Object[]{
                    p.getPatientId(),
                    p.getFirstName() + " " + p.getLastName(),
                    GenderMapper.toGUI(p.getGender()), // Convert M/F to Male/Female for display
                    p.getBloodGroup(),
                    p.getPhoneNumber(),
                    p.getEmail(),
                    p.getDateOfBirth()
                });
            }
        } catch (Exception ex) {
            // Demo data
            tableModel.addRow(new Object[]{1, "John Doe", "Male", "A+", "9876543210", "john@email.com", "1990-01-01"});
            tableModel.addRow(new Object[]{2, "Jane Smith", "Female", "B+", "9876543211", "jane@email.com", "1985-05-15"});
        }
    }
    
    private void searchPatients() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadPatients();
            return;
        }
        
        tableModel.setRowCount(0);
        try {
            List<Patient> patients = patientService.searchPatients(keyword);
            for (Patient p : patients) {
                tableModel.addRow(new Object[]{
                    p.getPatientId(),
                    p.getFirstName() + " " + p.getLastName(),
                    GenderMapper.toGUI(p.getGender()), // Convert M/F to Male/Female for display
                    p.getBloodGroup(),
                    p.getPhoneNumber(),
                    p.getEmail(),
                    p.getDateOfBirth()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Search error: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "⚠️ Please select a patient from the table to delete.", 
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int patientId = (int) tableModel.getValueAt(selectedRow, 0);
        String patientName = (String) tableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this patient?\n\n" +
            "Patient ID: " + patientId + "\n" +
            "Name: " + patientName + "\n\n" +
            "⚠️ This action cannot be undone!",
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean success = patientService.deletePatient(patientId);
                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "✓ Patient deleted successfully!\n\nPatient ID: " + patientId,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadPatients();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Failed to delete patient. Please try again.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error deleting patient: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        dobField.setText("");
        addressField.setText("");
        genderCombo.setSelectedIndex(0);
        bloodGroupCombo.setSelectedIndex(0);
    }
}

/**
 * Billing Panel - Working Implementation with Polymorphism
 */
class BillingPanel extends JPanel {
    private HospitalGUI parentFrame;
    private BillingService billingService;
    private JTextField amountField;
    private JComboBox<String> paymentTypeCombo;
    private JTextArea resultArea;
    
    public BillingPanel(HospitalGUI parent) {
        this.parentFrame = parent;
        this.billingService = new BillingService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(236, 240, 241));
        initializeUI();
    }
    
    private void initializeUI() {
        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(46, 204, 113));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("💳 Billing & Payment Processing");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        JButton backButton = new JButton("← Dashboard");
        backButton.setBackground(new Color(52, 73, 94));
        backButton.setForeground(Color.WHITE);
        backButton.setOpaque(true);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> parentFrame.showPanel("DASHBOARD"));
        topPanel.add(backButton, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel amountLabel = new JLabel("Amount (₹):");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(amountLabel, gbc);
        
        gbc.gridx = 1;
        amountField = new JTextField(20);
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(amountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel typeLabel = new JLabel("Payment Type:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(typeLabel, gbc);
        
        gbc.gridx = 1;
        paymentTypeCombo = new JComboBox<>(new String[]{
            "💵 Cash Payment",
            "💳 Card Payment",
            "📱 UPI Payment",
            "🏥 Insurance Payment",
            "📝 Cheque Payment",
            "🌐 Online Payment"
        });
        formPanel.add(paymentTypeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JButton processButton = new JButton("🔄 Process Payment");
        processButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        processButton.setBackground(new Color(46, 204, 113));
        processButton.setForeground(Color.WHITE);
        processButton.setOpaque(true);
        processButton.setBorderPainted(false);
        processButton.setFocusPainted(false);
        processButton.addActionListener(e -> processPayment());
        formPanel.add(processButton, gbc);
        
        add(formPanel, BorderLayout.NORTH);
        
        // Result area
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Payment Result"));
        resultArea = new JTextArea(20, 60);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);
        
        add(resultPanel, BorderLayout.CENTER);
    }
    
    private void processPayment() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            int selectedIndex = paymentTypeCombo.getSelectedIndex();
            Payment payment = null;
            
            switch (selectedIndex) {
                case 0: payment = new CashPayment(amount, amount + 100, "Cashier"); break;
                case 1: payment = new CardPayment(amount, "4111111111111111", "John Doe", CardPayment.CARD_VISA, "12/25", "123"); break;
                case 2: payment = new UPIPayment(amount, "patient@paytm", UPIPayment.APP_PAYTM); break;
                case 3: payment = new InsurancePayment(amount, "Health Insurance Co.", "POL-2024-001", amount * 0.8, amount * 0.2); break;
                case 4: payment = new ChequePayment(amount, "CHQ123456", "State Bank", "Main Branch", "2024-10-02", "Patient"); break;
                case 5: payment = new OnlinePayment(amount, OnlinePayment.GATEWAY_RAZORPAY, "patient@email.com", "9876543210", OnlinePayment.MODE_NET_BANKING); break;
            }
            
            String result = payment.processPayment();
            resultArea.setText("");
            resultArea.append("═══════════════════════════════════════════════════\n");
            resultArea.append("           POLYMORPHISM DEMONSTRATION\n");
            resultArea.append("═══════════════════════════════════════════════════\n\n");
            resultArea.append("Payment Type: " + payment.getPaymentMethod() + "\n");
            resultArea.append("Amount: ₹" + amount + "\n\n");
            resultArea.append("PROCESSING RESULT:\n");
            resultArea.append("───────────────────────────────────────────────────\n\n");
            resultArea.append(result);
            resultArea.append("\n\n✓ Payment processed successfully using polymorphism!\n");
            
            JOptionPane.showMessageDialog(this, "Payment processed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
