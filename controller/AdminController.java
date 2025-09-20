package controller;

import javax.swing.*;

import model.DatabaseManager;
import model.Student;
import model.Subject;
import view.AdminView;
import view.GradeManagementView;
import java.util.List;

public class AdminController {
    private DatabaseManager dbManager;
    private AdminView adminView;
    
    public AdminController(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    public void showAdminView() {
        adminView = new AdminView();
        
        // Set up event listeners
        adminView.getAddGradeButton().addActionListener(e -> showGradeManagement());
        adminView.getRefreshButton().addActionListener(e -> refreshData());
        adminView.getLogoutButton().addActionListener(e -> handleLogout());
        
        refreshData();
        adminView.setVisible(true);
    }
    
    private void refreshData() {
        List<Student> students = dbManager.getAllStudents();
        List<Subject> subjects = dbManager.getAllSubjects();
        
        adminView.updateStudentList(students);
        adminView.updateSubjectList(subjects);
    }
    
    private void showGradeManagement() {
        List<Student> students = dbManager.getAllStudents();
        Student selectedStudent = adminView.getSelectedStudent(students);
        
        if (selectedStudent == null) {
            JOptionPane.showMessageDialog(adminView, "กรุณาเลือกนักเรียนที่ต้องการจัดการเกรด");
            return;
        }
        
        new GradeManagementView(adminView, selectedStudent, dbManager).setVisible(true);
        // Refresh data after grade management
        refreshData();
    }
    
    private void handleLogout() {
        adminView.dispose();
        new LoginController().showLoginView();
    }
}