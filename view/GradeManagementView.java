package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.DatabaseManager;
import model.Enrollment;
import model.Student;
import model.Subject;
import java.awt.*;
import java.util.List;

public class GradeManagementView extends JDialog {
    private JTable enrollmentTable;
    private DefaultTableModel tableModel;
    private JButton updateGradeButton;
    private JButton closeButton;
    private Student student;
    private DatabaseManager dbManager;
    
    public GradeManagementView(JFrame parent, Student student, DatabaseManager dbManager) {
        super(parent, "จัดการเกรด - " + student.getFullName(), true);
        this.student = student;
        this.dbManager = dbManager;
        setLayout(new BorderLayout());
        
        // Student info
        JLabel studentInfoLabel = new JLabel("จัดการเกรดสำหรับ: " + student.getFullName() + 
                                           " (" + student.getStudentId() + ")", SwingConstants.CENTER);
        studentInfoLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        
        // Table
        String[] columns = {"รหัสวิชา", "ชื่อวิชา", "หน่วยกิต", "เกรดปัจจุบัน"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        enrollmentTable = new JTable(tableModel);
        enrollmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        enrollmentTable.setFont(new Font("Tahoma", Font.PLAIN, 12));
        enrollmentTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        
        refreshEnrollmentList();
        
        JScrollPane scrollPane = new JScrollPane(enrollmentTable);
        scrollPane.setPreferredSize(new Dimension(600, 300));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        updateGradeButton = new JButton("อัปเดตเกรด");
        updateGradeButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        closeButton = new JButton("ปิด");
        closeButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        
        updateGradeButton.addActionListener(e -> updateSelectedGrade());
        closeButton.addActionListener(e -> dispose());
        
        buttonPanel.add(updateGradeButton);
        buttonPanel.add(closeButton);
        
        add(studentInfoLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void refreshEnrollmentList() {
        tableModel.setRowCount(0);
        List<Enrollment> enrollments = dbManager.getStudentEnrollments(student.getStudentId());
        
        for (Enrollment enrollment : enrollments) {
            Subject subject = dbManager.getSubjectById(enrollment.getSubjectId());
            if (subject != null) {
                Object[] row = {
                    subject.getSubjectId(),
                    subject.getSubjectName(),
                    subject.getCredits(),
                    enrollment.getGrade() == null ? "ยังไม่ได้เกรด" : enrollment.getGrade()
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void updateSelectedGrade() {
        int selectedRow = enrollmentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "กรุณาเลือกรายวิชาที่ต้องการอัปเดตเกรด");
            return;
        }
        
        String subjectId = (String) tableModel.getValueAt(selectedRow, 0);
        String currentGrade = (String) tableModel.getValueAt(selectedRow, 3);
        
        String[] gradeOptions = {"A", "B+", "B", "C+", "C", "D+", "D", "F", "W"};
        String newGrade = (String) JOptionPane.showInputDialog(
            this,
            "เลือกเกรดใหม่สำหรับวิชา: " + tableModel.getValueAt(selectedRow, 1),
            "อัปเดตเกรด",
            JOptionPane.QUESTION_MESSAGE,
            null,
            gradeOptions,
            currentGrade.equals("ยังไม่ได้เกรด") ? "A" : currentGrade
        );
        
        if (newGrade != null) {
            if (dbManager.addGrade(student.getStudentId(), subjectId, newGrade)) {
                JOptionPane.showMessageDialog(this, "อัปเดตเกรดสำเร็จ");
                refreshEnrollmentList();
            } else {
                JOptionPane.showMessageDialog(this, "เกิดข้อผิดพลาดในการอัปเดตเกรด", 
                                            "ข้อผิดพลาด", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}