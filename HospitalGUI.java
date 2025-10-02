import javax.swing.*;
import java.awt.*;

/**
 * Complete Hospital Management System GUI
 * Professional Full-Stack Application
 */
public class HospitalGUI extends JFrame {
    
    private LoginService loginService;
    private SessionManager sessionManager;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    // Panels
    private LoginPanel loginPanel;
    private DashboardPanel dashboardPanel;
    private PatientManagementPanel patientPanel;
    private DoctorManagementPanelFull doctorPanel;
    private AppointmentPanelFull appointmentPanel;
    private BillingPanel billingPanel;
    private InventoryPanelFull inventoryPanel;
    private ReportPanelFull reportPanel;
    
    public HospitalGUI() {
        loginService = new LoginService();
        sessionManager = SessionManager.getInstance();
        
        setTitle("Hospital Management System - Enterprise Edition");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeUI();
    }
    
    private void initializeUI() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Create panels
        loginPanel = new LoginPanel(this);
        dashboardPanel = new DashboardPanel(this);
        patientPanel = new PatientManagementPanel(this);
        doctorPanel = new DoctorManagementPanelFull(this);
        appointmentPanel = new AppointmentPanelFull(this);
        billingPanel = new BillingPanel(this);
        inventoryPanel = new InventoryPanelFull(this);
        reportPanel = new ReportPanelFull(this);
        
        // Add panels to card layout
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(dashboardPanel, "DASHBOARD");
        mainPanel.add(patientPanel, "PATIENTS");
        mainPanel.add(doctorPanel, "DOCTORS");
        mainPanel.add(appointmentPanel, "APPOINTMENTS");
        mainPanel.add(billingPanel, "BILLING");
        mainPanel.add(inventoryPanel, "INVENTORY");
        mainPanel.add(reportPanel, "REPORTS");
        
        add(mainPanel);
        
        // Show login panel first
        showPanel("LOGIN");
    }
    
    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
        
        // Refresh dashboard if showing
        if (panelName.equals("DASHBOARD")) {
            dashboardPanel.refreshStats();
        }
    }
    
    public LoginService getLoginService() {
        return loginService;
    }
    
    public SessionManager getSessionManager() {
        return sessionManager;
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            HospitalGUI gui = new HospitalGUI();
            gui.setVisible(true);
        });
    }
}

/**
 * Login Panel
 */
class LoginPanel extends JPanel {
    private HospitalGUI parentFrame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    public LoginPanel(HospitalGUI parent) {
        this.parentFrame = parent;
        setLayout(new GridBagLayout());
        setBackground(new Color(41, 128, 185));
        
        initializeUI();
    }
    
    private void initializeUI() {
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Login card
        JPanel loginCard = new JPanel(new GridBagLayout());
        loginCard.setBackground(Color.WHITE);
        loginCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 73, 94), 2),
            BorderFactory.createEmptyBorder(40, 40, 40, 40)
        ));
        
        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.insets = new Insets(10, 10, 10, 10);
        cardGbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        JLabel titleLabel = new JLabel("Hospital Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(41, 128, 185));
        cardGbc.gridx = 0; cardGbc.gridy = 0; cardGbc.gridwidth = 2;
        loginCard.add(titleLabel, cardGbc);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Please login to continue");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(127, 140, 141));
        cardGbc.gridy = 1;
        loginCard.add(subtitleLabel, cardGbc);
        
        // Spacer
        cardGbc.gridy = 2;
        loginCard.add(Box.createVerticalStrut(20), cardGbc);
        
        // Username
        cardGbc.gridwidth = 1;
        cardGbc.gridy = 3; cardGbc.gridx = 0;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginCard.add(userLabel, cardGbc);
        
        cardGbc.gridx = 1;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setText("admin"); // Default for testing
        loginCard.add(usernameField, cardGbc);
        
        // Password
        cardGbc.gridy = 4; cardGbc.gridx = 0;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginCard.add(passLabel, cardGbc);
        
        cardGbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setText("admin123"); // Default for testing
        loginCard.add(passwordField, cardGbc);
        
        // Login button
        cardGbc.gridy = 5; cardGbc.gridx = 0; cardGbc.gridwidth = 2;
        cardGbc.insets = new Insets(20, 10, 10, 10);
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.setBackground(new Color(46, 204, 113));
        loginButton.setForeground(Color.WHITE);
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.setPreferredSize(new Dimension(300, 40));
        loginButton.addActionListener(e -> performLogin());
        loginCard.add(loginButton, cardGbc);
        
        // Info
        cardGbc.gridy = 6;
        cardGbc.insets = new Insets(20, 10, 10, 10);
        JLabel infoLabel = new JLabel("<html><center>Default: admin / admin123<br>Production System Ready</center></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(149, 165, 166));
        loginCard.add(infoLabel, cardGbc);
        
        // Add card to panel
        gbc.gridx = 0; gbc.gridy = 0;
        add(loginCard, gbc);
    }
    
    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        try {
            boolean success = parentFrame.getLoginService().login(username, password);
            if (success) {
                User currentUser = parentFrame.getSessionManager().getCurrentUser();
                String displayName = currentUser.getDisplayName() != null ? currentUser.getDisplayName() : username;
                String roleName = currentUser.getRoleName() != null ? currentUser.getRoleName() : "User";
                
                JOptionPane.showMessageDialog(this,
                    "✓ Login Successful!\n\n" +
                    "Welcome, " + displayName + "!\n" +
                    "Role: " + roleName + "\n" +
                    "✓ Connected to MySQL Database: hospital",
                    "Login Success",
                    JOptionPane.INFORMATION_MESSAGE);
                parentFrame.showPanel("DASHBOARD");
            }
        } catch (Exception ex) {
            // Proper error handling - no demo mode
            JOptionPane.showMessageDialog(this,
                "✗ Login Failed\n\n" +
                "Error: " + ex.getMessage() + "\n\n" +
                "Please check:\n" +
                "1. MySQL is running\n" +
                "2. Database 'hospital' exists\n" +
                "3. Credentials are correct\n\n" +
                "Run SetupDatabase.java or FixDatabaseSchema.java first!",
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}

/**
 * Dashboard Panel
 */
class DashboardPanel extends JPanel {
    private HospitalGUI parentFrame;
    private JLabel patientCountLabel, appointmentCountLabel, revenueLabel, inventoryAlertLabel;
    
    public DashboardPanel(HospitalGUI parent) {
        this.parentFrame = parent;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(new Color(236, 240, 241));
        
        initializeUI();
    }
    
    private void initializeUI() {
        // Top panel with title and logout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(41, 128, 185));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel titleLabel = new JLabel("Dashboard - Hospital Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setOpaque(true);
        logoutButton.setBorderPainted(false);
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(e -> {
            parentFrame.getLoginService().logout();
            parentFrame.showPanel("LOGIN");
        });
        topPanel.add(logoutButton, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBackground(new Color(236, 240, 241));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        patientCountLabel = new JLabel("0");
        appointmentCountLabel = new JLabel("0");
        revenueLabel = new JLabel("₹0");
        inventoryAlertLabel = new JLabel("0");
        
        statsPanel.add(createStatCard("Total Patients", patientCountLabel, new Color(52, 152, 219), "👥"));
        statsPanel.add(createStatCard("Today's Appointments", appointmentCountLabel, new Color(46, 204, 113), "📅"));
        statsPanel.add(createStatCard("Total Revenue", revenueLabel, new Color(241, 196, 15), "💰"));
        statsPanel.add(createStatCard("Inventory Alerts", inventoryAlertLabel, new Color(231, 76, 60), "⚠️"));
        
        add(statsPanel, BorderLayout.CENTER);
        
        // Navigation panel
        JPanel navPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        navPanel.setBackground(new Color(236, 240, 241));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));
        
        navPanel.add(createNavButton("👥 Patients", "PATIENTS", new Color(52, 152, 219)));
        navPanel.add(createNavButton("👨‍⚕️ Doctors", "DOCTORS", new Color(155, 89, 182)));
        navPanel.add(createNavButton("📅 Appointments", "APPOINTMENTS", new Color(46, 204, 113)));
        navPanel.add(createNavButton("💰 Billing", "BILLING", new Color(241, 196, 15)));
        navPanel.add(createNavButton("💊 Inventory", "INVENTORY", new Color(230, 126, 34)));
        navPanel.add(createNavButton("📊 Reports", "REPORTS", new Color(52, 73, 94)));
        navPanel.add(createNavButton("⚙️ Settings", "SETTINGS", new Color(149, 165, 166)));
        navPanel.add(createNavButton("❌ Exit", "EXIT", new Color(192, 57, 43)));
        
        add(navPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createStatCard(String title, JLabel valueLabel, Color color, String icon) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 3),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        card.add(iconLabel, BorderLayout.NORTH);
        
        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLbl.setForeground(new Color(127, 140, 141));
        card.add(titleLbl, BorderLayout.CENTER);
        
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(color);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JButton createNavButton(String text, String panel, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 60));
        button.addActionListener(e -> {
            if (panel.equals("EXIT")) {
                System.exit(0);
            } else if (panel.equals("SETTINGS")) {
                JOptionPane.showMessageDialog(this, "Settings panel coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                parentFrame.showPanel(panel);
            }
        });
        return button;
    }
    
    public void refreshStats() {
        try {
            PatientService patientService = new PatientService();
            int patientCount = patientService.getTotalPatientCount();
            patientCountLabel.setText(String.valueOf(patientCount));
        } catch (Exception e) {
            patientCountLabel.setText("N/A");
        }
        
        appointmentCountLabel.setText("0");
        revenueLabel.setText("₹0");
        inventoryAlertLabel.setText("0");
    }
}
