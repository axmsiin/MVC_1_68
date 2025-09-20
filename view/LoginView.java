package view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JRadioButton studentRadio, adminRadio;
    
    public LoginView() {
        // Set Thai font for better display
        setThaiFont();
        
        setTitle("เข้าสู่ระบบลงทะเบียนเรียน");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Title
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("ระบบลงทะเบียนเรียน", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        mainPanel.add(titleLabel, gbc);
        
        // Username
        gbc.gridwidth = 1; gbc.gridy++;
        gbc.gridx = 0;
        JLabel usernameLabel = new JLabel("ชื่อผู้ใช้:");
        usernameLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(usernameLabel, gbc);
        gbc.gridx = 1;
        usernameField = new JTextField(15);
        usernameField.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridy++;
        gbc.gridx = 0;
        JLabel passwordLabel = new JLabel("รหัสผ่าน:");
        passwordLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(passwordLabel, gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(passwordField, gbc);
        
        // User type
        gbc.gridy++;
        gbc.gridx = 0;
        JLabel userTypeLabel = new JLabel("ประเภทผู้ใช้:");
        userTypeLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(userTypeLabel, gbc);
        gbc.gridx = 1;
        JPanel radioPanel = new JPanel(new FlowLayout());
        studentRadio = new JRadioButton("นักเรียน", true);
        studentRadio.setFont(new Font("Tahoma", Font.PLAIN, 12));
        adminRadio = new JRadioButton("ผู้ดูแลระบบ");
        adminRadio.setFont(new Font("Tahoma", Font.PLAIN, 12));
        ButtonGroup group = new ButtonGroup();
        group.add(studentRadio);
        group.add(adminRadio);
        radioPanel.add(studentRadio);
        radioPanel.add(adminRadio);
        mainPanel.add(radioPanel, gbc);
        
        // Login button
        gbc.gridy++;
        gbc.gridx = 0; gbc.gridwidth = 2;
        loginButton = new JButton("เข้าสู่ระบบ");
        loginButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        mainPanel.add(loginButton, gbc);
        
        // Info panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        JTextArea infoArea = new JTextArea(
            "ข้อมูลสำหรับทดสอบ:\n" +
            "นักเรียน: username = รหัสนักเรียน (เช่น 69001001), password = password\n" +
            "ผู้ดูแลระบบ: username = admin, password = admin"
        );
        infoArea.setFont(new Font("Tahoma", Font.PLAIN, 11));
        infoArea.setEditable(false);
        infoArea.setBackground(getBackground());
        infoPanel.add(infoArea, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(null);
    }
    
    private void setThaiFont() {
        // Set default Thai font for the entire application
        try {
            UIManager.setLookAndFeel(UIManager.getLookAndFeel());
            
            // Set default font for all components
            Font thaiFont = new Font("Tahoma", Font.PLAIN, 12);
            UIManager.put("Label.font", thaiFont);
            UIManager.put("Button.font", thaiFont);
            UIManager.put("TextField.font", thaiFont);
            UIManager.put("TextArea.font", thaiFont);
            UIManager.put("RadioButton.font", thaiFont);
            UIManager.put("CheckBox.font", thaiFont);
            UIManager.put("ComboBox.font", thaiFont);
            UIManager.put("Table.font", thaiFont);
            UIManager.put("TableHeader.font", thaiFont);
            UIManager.put("TabbedPane.font", thaiFont);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Getters
    public String getUsername() { return usernameField.getText(); }
    public String getPassword() { return new String(passwordField.getPassword()); }
    public boolean isStudentSelected() { return studentRadio.isSelected(); }
    public JButton getLoginButton() { return loginButton; }
}
