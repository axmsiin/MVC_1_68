package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Student;
import model.Subject;
import java.awt.*;
import java.util.List;

public class AdminView extends JFrame {
    private JTable studentTable;
    private DefaultTableModel studentTableModel;
    private JTable subjectTable;
    private DefaultTableModel subjectTableModel;
    private JButton addGradeButton;
    private JButton refreshButton;
    private JButton logoutButton;
    
    public AdminView() {
        setTitle("ระบบจัดการผู้ดูแล");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("ระบบจัดการผู้ดูแล", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        topPanel.add(titleLabel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        refreshButton = new JButton("รีเฟรช");
        refreshButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        logoutButton = new JButton("ออกจากระบบ");
        logoutButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        buttonPanel.add(refreshButton);
        buttonPanel.add(logoutButton);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        // Main panel with tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        // Students tab
        JPanel studentsPanel = new JPanel(new BorderLayout());
        String[] studentColumns = {"รหัสนักเรียน", "ชื่อ-นามสกุล", "อายุ", "โรงเรียน", "อีเมล"};
        studentTableModel = new DefaultTableModel(studentColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(studentTableModel);
        studentTable.setFont(new Font("Tahoma", Font.PLAIN, 12));
        studentTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        JScrollPane studentScrollPane = new JScrollPane(studentTable);
        studentsPanel.add(studentScrollPane, BorderLayout.CENTER);
        
        JPanel studentButtonPanel = new JPanel(new FlowLayout());
        addGradeButton = new JButton("จัดการเกรด");
        addGradeButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        studentButtonPanel.add(addGradeButton);
        studentsPanel.add(studentButtonPanel, BorderLayout.SOUTH);
        
        tabbedPane.addTab("นักเรียน", studentsPanel);
        
        // Subjects tab
        JPanel subjectsPanel = new JPanel(new BorderLayout());
        String[] subjectColumns = {"รหัสวิชา", "ชื่อวิชา", "หน่วยกิต", "อาจารย์", 
                                  "วิชาบังคับก่อน", "จำนวนรับ", "ลงทะเบียนแล้ว"};
        subjectTableModel = new DefaultTableModel(subjectColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        subjectTable = new JTable(subjectTableModel);
        subjectTable.setFont(new Font("Tahoma", Font.PLAIN, 12));
        subjectTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        JScrollPane subjectScrollPane = new JScrollPane(subjectTable);
        subjectsPanel.add(subjectScrollPane, BorderLayout.CENTER);
        
        tabbedPane.addTab("รายวิชา", subjectsPanel);
        
        add(topPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
    
    public void updateStudentList(List<Student> students) {
        studentTableModel.setRowCount(0);
        for (Student student : students) {
            Object[] row = {
                student.getStudentId(),
                student.getFullName(),
                student.getAge(),
                student.getCurrentSchool(),
                student.getEmail()
            };
            studentTableModel.addRow(row);
        }
    }
    
    public void updateSubjectList(List<Subject> subjects) {
        subjectTableModel.setRowCount(0);
        for (Subject subject : subjects) {
            Object[] row = {
                subject.getSubjectId(),
                subject.getSubjectName(),
                subject.getCredits(),
                subject.getInstructor(),
                subject.getPrerequisiteId() == null ? "-" : subject.getPrerequisiteId(),
                subject.getMaxStudents() == -1 ? "ไม่จำกัด" : String.valueOf(subject.getMaxStudents()),
                subject.getCurrentEnrolled()
            };
            subjectTableModel.addRow(row);
        }
    }
    
    public Student getSelectedStudent(List<Student> students) {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow >= 0) {
            String studentId = (String) studentTableModel.getValueAt(selectedRow, 0);
            return students.stream()
                    .filter(s -> s.getStudentId().equals(studentId))
                    .findFirst().orElse(null);
        }
        return null;
    }
    
    // Getters
    public JButton getAddGradeButton() { return addGradeButton; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getLogoutButton() { return logoutButton; }
}
