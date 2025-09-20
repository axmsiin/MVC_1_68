package controller;

import javax.swing.*;
import model.DatabaseManager;
import model.Enrollment;
import model.RegistrationWithMaxStudentsModel;
import model.RegistrationWithoutMaxStudentsModel;
import model.Student;
import model.Subject;
import model.ValidationResult;
import view.StudentProfileView;
import view.StudentRegistrationView;
import view.SubjectDetailView;
import java.util.List;

public class StudentController {
    private Student student;
    private DatabaseManager dbManager;
    private StudentRegistrationView registrationView;
    private RegistrationWithMaxStudentsModel maxStudentsModel;
    private RegistrationWithoutMaxStudentsModel noMaxStudentsModel;
    
    public StudentController(Student student, DatabaseManager dbManager) {
        this.student = student;
        this.dbManager = dbManager;
        this.maxStudentsModel = new RegistrationWithMaxStudentsModel();
        this.noMaxStudentsModel = new RegistrationWithoutMaxStudentsModel();
    }
    
    public void showRegistrationView() {
        registrationView = new StudentRegistrationView(student.getFullName());
        
        // Set up event listeners
        registrationView.getRegisterButton().addActionListener(e -> handleRegistration());
        registrationView.getDetailButton().addActionListener(e -> showSubjectDetail());
        registrationView.getProfileButton().addActionListener(e -> showStudentProfile());
        registrationView.getLogoutButton().addActionListener(e -> handleLogout());
        
        updateAvailableSubjects();
        registrationView.setVisible(true);
    }
    
    private void updateAvailableSubjects() {
        List<Subject> availableSubjects = dbManager.getAvailableSubjectsForStudent(student.getStudentId());
        registrationView.updateSubjectList(availableSubjects);
    }
    
    private void handleRegistration() {
        List<Subject> availableSubjects = dbManager.getAvailableSubjectsForStudent(student.getStudentId());
        Subject selectedSubject = registrationView.getSelectedSubject(availableSubjects);
        
        if (selectedSubject == null) {
            JOptionPane.showMessageDialog(registrationView, "กรุณาเลือกรายวิชาที่ต้องการลงทะเบียน");
            return;
        }
        
        // Validate using appropriate model
        ValidationResult result;
        if (selectedSubject.getMaxStudents() == -1) {
            result = noMaxStudentsModel.validateRegistration(student.getStudentId(), selectedSubject.getSubjectId());
        } else {
            result = maxStudentsModel.validateRegistration(student.getStudentId(), selectedSubject.getSubjectId());
        }
        
        if (!result.isValid()) {
            JOptionPane.showMessageDialog(registrationView, result.getMessage(), 
                                        "ไม่สามารถลงทะเบียนได้", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Additional validations
        if (student.getAge() < 15) {
            JOptionPane.showMessageDialog(registrationView, "นักเรียนต้องมีอายุอย่างน้อย 15 ปี", 
                                        "ไม่สามารถลงทะเบียนได้", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (selectedSubject.hasPrerequisite()) {
            if (!dbManager.hasCompletedPrerequisite(student.getStudentId(), selectedSubject.getPrerequisiteId())) {
                Subject prerequisite = dbManager.getSubjectById(selectedSubject.getPrerequisiteId());
                JOptionPane.showMessageDialog(registrationView, 
                    "ต้องเรียนวิชา " + (prerequisite != null ? prerequisite.getSubjectName() : selectedSubject.getPrerequisiteId()) + 
                    " และได้เกรดก่อน", "ไม่สามารถลงทะเบียนได้", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        
        // Attempt to enroll
        if (dbManager.enrollStudent(student.getStudentId(), selectedSubject.getSubjectId())) {
            JOptionPane.showMessageDialog(registrationView, 
                "ลงทะเบียนวิชา " + selectedSubject.getSubjectName() + " สำเร็จ");
            // Return to student profile as required
            showStudentProfile();
        } else {
            JOptionPane.showMessageDialog(registrationView, "เกิดข้อผิดพลาดในการลงทะเบียน", 
                                        "ข้อผิดพลาด", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showSubjectDetail() {
        List<Subject> availableSubjects = dbManager.getAvailableSubjectsForStudent(student.getStudentId());
        Subject selectedSubject = registrationView.getSelectedSubject(availableSubjects);
        
        if (selectedSubject == null) {
            JOptionPane.showMessageDialog(registrationView, "กรุณาเลือกรายวิชาที่ต้องการดูรายละเอียด");
            return;
        }
        
        new SubjectDetailView(registrationView, selectedSubject).setVisible(true);
    }
    
    private void showStudentProfile() {
        List<Enrollment> enrollments = dbManager.getStudentEnrollments(student.getStudentId());
        new StudentProfileView(registrationView, student, enrollments, dbManager).setVisible(true);
        // Refresh the main view after showing profile
        updateAvailableSubjects();
    }
    
    private void handleLogout() {
        registrationView.dispose();
        new LoginController().showLoginView();
    }
}
