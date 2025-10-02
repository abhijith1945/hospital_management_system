import javax.swing.*;
import java.awt.*;

/**
 * COMPLETE Hospital Management System - Integrated GUI
 * This is the final integrated version with all 9 tasks completed
 */
public class FinalHospitalGUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private SessionManager sessionManager;
    
    // Service layers
    private PatientService patientService;
    private AppointmentService appointmentService;
    private BillingService billingService;
    private InventoryService inventoryService;
    
    public FinalHospitalGUI() {
        setTitle("Hospital Management System - Complete Edition");
        setSize(1400, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize services
        sessionManager = SessionManager.getInstance();
        patientService = new PatientService();
        appointmentService = new AppointmentService();
        billingService = new BillingService();
        inventoryService = new InventoryService();
        
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Initialize UI
        initializeUI();
        
        setVisible(true);
    }
    
    private void initializeUI() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Add all panels
        mainPanel.add(new LoginPanel(this), "LOGIN");
        mainPanel.add(new DashboardPanel(this), "DASHBOARD");
        mainPanel.add(new PatientManagementPanel(this, patientService), "PATIENT");
        mainPanel.add(new DoctorManagementPanelFull(this), "DOCTOR");
        mainPanel.add(new AppointmentPanelFull(this, appointmentService), "APPOINTMENT");
        mainPanel.add(new BillingPanel(this, billingService), "BILLING");
        mainPanel.add(new InventoryPanelFull(this, inventoryService), "INVENTORY");
        mainPanel.add(new ReportPanelFull(this), "REPORT");
        
        add(mainPanel);
        
        // Show login panel first
        showPanel("LOGIN");
    }
    
    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }
    
    public SessionManager getSessionManager() {
        return sessionManager;
    }
    
    /**
     * Login Panel with Enhanced UI
     */
    class LoginPanel extends JPanel {
        private FinalHospitalGUI parentFrame;
        private JTextField usernameField;
        private JPasswordField passwordField;
        private LoginService loginService;
        
        public LoginPanel(FinalHospitalGUI parent) {
            this.parentFrame = parent;
            this.loginService = new LoginService();
            
            setLayout(new GridBagLayout());
            setBackground(new Color(236, 240, 241));
            initializeUI();
        }
        
        private void initializeUI() {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            
            // Login container
            JPanel loginContainer = new JPanel();
            loginContainer.setLayout(new BoxLayout(loginContainer, BoxLayout.Y_AXIS));
            loginContainer.setBackground(Color.WHITE);
            loginContainer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219), 3),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
            ));
            
            // Title
            JLabel titleLabel = new JLabel("🏥 Hospital Management System");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
            titleLabel.setForeground(new Color(52, 73, 94));
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            loginContainer.add(titleLabel);
            
            loginContainer.add(Box.createVerticalStrut(10));
            
            JLabel subtitleLabel = new JLabel("Complete Healthcare Solution");
            subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            subtitleLabel.setForeground(new Color(127, 140, 141));
            subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            loginContainer.add(subtitleLabel);
            
            loginContainer.add(Box.createVerticalStrut(30));
            
            // Username
            JLabel usernameLabel = new JLabel("Username:");
            usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            loginContainer.add(usernameLabel);
            
            usernameField = new JTextField(25);
            usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            usernameField.setMaximumSize(new Dimension(400, 35));
            usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
            loginContainer.add(usernameField);
            
            loginContainer.add(Box.createVerticalStrut(15));
            
            // Password
            JLabel passwordLabel = new JLabel("Password:");
            passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            loginContainer.add(passwordLabel);
            
            passwordField = new JPasswordField(25);
            passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            passwordField.setMaximumSize(new Dimension(400, 35));
            passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
            loginContainer.add(passwordField);
            
            loginContainer.add(Box.createVerticalStrut(25));
            
            // Login button
            JButton loginButton = new JButton("🔐 LOGIN");
            loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
            loginButton.setBackground(new Color(52, 152, 219));
            loginButton.setForeground(Color.WHITE);
            loginButton.setFocusPainted(false);
            loginButton.setMaximumSize(new Dimension(400, 45));
            loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            loginButton.addActionListener(e -> performLogin());
            loginContainer.add(loginButton);
            
            loginContainer.add(Box.createVerticalStrut(15));
            
            // Demo credentials info
            JPanel demoInfoPanel = new JPanel();
            demoInfoPanel.setBackground(new Color(241, 196, 15, 30));
            demoInfoPanel.setBorder(BorderFactory.createLineBorder(new Color(243, 156, 18), 1));
            demoInfoPanel.setLayout(new BoxLayout(demoInfoPanel, BoxLayout.Y_AXIS));
            demoInfoPanel.setMaximumSize(new Dimension(400, 80));
            
            JLabel demoLabel = new JLabel("Demo Credentials:");
            demoLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            demoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            demoInfoPanel.add(demoLabel);
            
            JLabel demoCredsLabel = new JLabel("Username: admin | Password: admin123");
            demoCredsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            demoCredsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            demoInfoPanel.add(demoCredsLabel);
            
            loginContainer.add(demoInfoPanel);
            
            // Enter key support
            passwordField.addActionListener(e -> performLogin());
            
            gbc.gridx = 0;
            gbc.gridy = 0;
            add(loginContainer, gbc);
        }
        
        private void performLogin() {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter both username and password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                User user = loginService.login(username, password);
                
                if (user != null) {
                    JOptionPane.showMessageDialog(this,
                        "✓ Login successful!\n\nWelcome, " + user.getUsername() + "!",
                        "Login Success",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    parentFrame.showPanel("DASHBOARD");
                    
                    // Clear fields
                    usernameField.setText("");
                    passwordField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Invalid username or password.\nPlease try again.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                    passwordField.setText("");
                }
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Login error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Enhanced Dashboard Panel with Statistics
     */
    class DashboardPanel extends JPanel {
        private FinalHospitalGUI parentFrame;
        
        public DashboardPanel(FinalHospitalGUI parent) {
            this.parentFrame = parent;
            setLayout(new BorderLayout());
            setBackground(new Color(236, 240, 241));
            initializeUI();
        }
        
        private void initializeUI() {
            // Top bar
            JPanel topBar = new JPanel(new BorderLayout());
            topBar.setBackground(new Color(52, 73, 94));
            topBar.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            
            JLabel titleLabel = new JLabel("🏥 Hospital Management Dashboard");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            titleLabel.setForeground(Color.WHITE);
            topBar.add(titleLabel, BorderLayout.WEST);
            
            JButton logoutButton = new JButton("🚪 Logout");
            logoutButton.setBackground(new Color(231, 76, 60));
            logoutButton.setForeground(Color.WHITE);
            logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            logoutButton.setFocusPainted(false);
            logoutButton.addActionListener(e -> {
                sessionManager.logout();
                parentFrame.showPanel("LOGIN");
            });
            topBar.add(logoutButton, BorderLayout.EAST);
            
            add(topBar, BorderLayout.NORTH);
            
            // Stats cards
            JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
            statsPanel.setBackground(new Color(236, 240, 241));
            statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            statsPanel.add(createStatCard("👥 Total Patients", "0", new Color(52, 152, 219)));
            statsPanel.add(createStatCard("⚕️ Total Doctors", "3", new Color(46, 204, 113)));
            statsPanel.add(createStatCard("📅 Appointments", "0", new Color(155, 89, 182)));
            statsPanel.add(createStatCard("💰 Revenue", "₹0", new Color(241, 196, 15)));
            
            add(statsPanel, BorderLayout.NORTH);
            
            // Navigation grid
            JPanel navPanel = new JPanel(new GridLayout(3, 3, 15, 15));
            navPanel.setBackground(new Color(236, 240, 241));
            navPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            navPanel.add(createNavButton("👥 Patient Management", "PATIENT", new Color(52, 152, 219)));
            navPanel.add(createNavButton("⚕️ Doctor Management", "DOCTOR", new Color(46, 204, 113)));
            navPanel.add(createNavButton("📅 Appointments", "APPOINTMENT", new Color(155, 89, 182)));
            navPanel.add(createNavButton("💰 Billing", "BILLING", new Color(241, 196, 15)));
            navPanel.add(createNavButton("💊 Inventory", "INVENTORY", new Color(230, 126, 34)));
            navPanel.add(createNavButton("📊 Reports", "REPORT", new Color(231, 76, 60)));
            navPanel.add(createNavButton("⚙️ Settings", "DASHBOARD", new Color(149, 165, 166)));
            navPanel.add(createNavButton("👤 User Profile", "DASHBOARD", new Color(52, 73, 94)));
            navPanel.add(createNavButton("❓ Help", "DASHBOARD", new Color(127, 140, 141)));
            
            add(navPanel, BorderLayout.CENTER);
        }
        
        private JPanel createStatCard(String title, String value, Color color) {
            JPanel card = new JPanel();
            card.setLayout(new BorderLayout(10, 10));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));
            
            JLabel titleLabel = new JLabel(title);
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            titleLabel.setForeground(color);
            card.add(titleLabel, BorderLayout.NORTH);
            
            JLabel valueLabel = new JLabel(value);
            valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
            valueLabel.setForeground(new Color(52, 73, 94));
            card.add(valueLabel, BorderLayout.CENTER);
            
            return card;
        }
        
        private JButton createNavButton(String text, String panelName, Color color) {
            JButton button = new JButton(text);
            button.setFont(new Font("Segoe UI", Font.BOLD, 16));
            button.setBackground(color);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
            button.addActionListener(e -> parentFrame.showPanel(panelName));
            return button;
        }
    }
    
    /**
     * Main method - Application entry point
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new FinalHospitalGUI();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Error starting application:\n" + e.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
