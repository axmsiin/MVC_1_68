package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Subject;
import java.awt.*;
import java.util.List;

public class StudentRegistrationView extends JFrame {
    private JTable subjectTable;
    private DefaultTableModel tableModel;
    private JButton registerButton;
    private JButton detailButton;
    private JButton profileButton;
    private JButton logoutButton;
    private JLabel studentInfoLabel;
    
    public StudentRegistrationView(String studentName) {
        setTitle("หน้าลงทะเบียนเรียน - " + studentName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        studentInfoLabel = new JLabel("ยินดีต้อนรับ: " + studentName, SwingConstants.CENTER);
        studentInfoLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        topPanel.add(studentInfoLabel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        profileButton = new JButton("ประวัตินักเรียน");
        profileButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        logoutButton = new JButton("ออกจากระบบ");
        logoutButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        buttonPanel.add(profileButton);
        buttonPanel.add(logoutButton);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        // Table
        String[] columns = {"รหัสวิชา", "ชื่อวิชา", "หน่วยกิต", "อาจารย์ผู้สอน", 
                           "วิชาบังคับก่อน", "จำนวนรับ", "ลงทะเบียนแล้ว"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        subjectTable = new JTable(tableModel);
        subjectTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        subjectTable.setFont(new Font("Tahoma", Font.PLAIN, 12));
        subjectTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(subjectTable);
        
        // Bottom panel
        JPanel bottomPanel = new JPanel(new FlowLayout());
        detailButton = new JButton("ดูรายละเอียดวิชา");
        detailButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        registerButton = new JButton("ลงทะเบียนเรียน");
        registerButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        bottomPanel.add(detailButton);
        bottomPanel.add(registerButton);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
    
    public void updateSubjectList(List<Subject> subjects) {
        tableModel.setRowCount(0);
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
            tableModel.addRow(row);
        }
    }
    
    public Subject getSelectedSubject(List<Subject> subjects) {
        int selectedRow = subjectTable.getSelectedRow();
        if (selectedRow >= 0) {
            String subjectId = (String) tableModel.getValueAt(selectedRow, 0);
            return subjects.stream()
                    .filter(s -> s.getSubjectId().equals(subjectId))
                    .findFirst().orElse(null);
        }
        return null;
    }
    
    // Getters
    public JButton getRegisterButton() { return registerButton; }
    public JButton getDetailButton() { return detailButton; }
    public JButton getProfileButton() { return profileButton; }
    public JButton getLogoutButton() { return logoutButton; }
}