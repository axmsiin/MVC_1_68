package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.DatabaseManager;
import model.Enrollment;
import model.Student;
import model.Subject;
import java.awt.*;
import java.util.List;

public class StudentProfileView extends JDialog {
    // private JLabel studentInfoLabel;
    private JTable enrollmentTable;
    private DefaultTableModel tableModel;
    private JButton closeButton;
    
    public StudentProfileView(JFrame parent, Student student, List<Enrollment> enrollments, DatabaseManager dbManager) {
        super(parent, "ประวัตินักเรียน", true);
        setLayout(new BorderLayout());
        
        // Student info panel
        JPanel infoPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        infoPanel.add(new JLabel("รหัสนักเรียน:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(new JLabel(student.getStudentId()), gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        infoPanel.add(new JLabel("ชื่อ-นามสกุล:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(new JLabel(student.getFullName()), gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        infoPanel.add(new JLabel("อายุ:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(new JLabel(student.getAge() + " ปี"), gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        infoPanel.add(new JLabel("โรงเรียน:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(new JLabel(student.getCurrentSchool()), gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        infoPanel.add(new JLabel("อีเมล:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(new JLabel(student.getEmail()), gbc);
        
        // Enrollment table
        String[] columns = {"รหัสวิชา", "ชื่อวิชา", "หน่วยกิต", "เกรด"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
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
        
        enrollmentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(enrollmentTable);
        scrollPane.setPreferredSize(new Dimension(600, 300));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        closeButton = new JButton("ปิด");
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        
        add(infoPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(parent);
    }
}
