package controller;

import javax.swing.*;
import model.DatabaseManager;
import model.Student;
import view.LoginView;

public class LoginController {
    private LoginView loginView;
    private DatabaseManager dbManager;
    
    public LoginController() {
        dbManager = new DatabaseManager();
    }
    
    public void showLoginView() {
        loginView = new LoginView();
        loginView.getLoginButton().addActionListener(e -> handleLogin());
        loginView.setVisible(true);
    }
    
    private void handleLogin() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();
        boolean isStudent = loginView.isStudentSelected();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(loginView, "กรุณากรอกชื่อผู้ใช้และรหัสผ่าน");
            return;
        }
        
        if (isStudent) {
            // Student login: username = student ID, password = "password"
            if (password.equals("password")) {
                Student student = dbManager.getStudentById(username);
                if (student != null) {
                    loginView.dispose();
                    new StudentController(student, dbManager).showRegistrationView();
                } else {
                    JOptionPane.showMessageDialog(loginView, "ไม่พบรหัสนักเรียน");
                }
            } else {
                JOptionPane.showMessageDialog(loginView, "รหัสผ่านไม่ถูกต้อง");
            }
        } else {
            // Admin login
            if (username.equals("admin") && password.equals("admin")) {
                loginView.dispose();
                new AdminController(dbManager).showAdminView();
            } else {
                JOptionPane.showMessageDialog(loginView, "ชื่อผู้ใช้หรือรหัสผ่านไม่ถูกต้อง");
            }
        }
    }
}
