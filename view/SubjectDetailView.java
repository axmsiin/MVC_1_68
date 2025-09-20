package view;

import javax.swing.*;
import model.Subject;
import java.awt.*;

public class SubjectDetailView extends JDialog {
    private JLabel subjectIdLabel, subjectNameLabel, creditsLabel;
    private JLabel instructorLabel, prerequisiteLabel;
    private JLabel maxStudentsLabel, currentEnrolledLabel, availableLabel;
    private JButton closeButton;
    
    public SubjectDetailView(JFrame parent, Subject subject) {
        super(parent, "รายละเอียดวิชา", true);
        setLayout(new BorderLayout());
        
        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Subject details
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel subjectIdTitle = new JLabel("รหัสวิชา:");
        subjectIdTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(subjectIdTitle, gbc);
        gbc.gridx = 1;
        subjectIdLabel = new JLabel(subject.getSubjectId());
        subjectIdLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        mainPanel.add(subjectIdLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel subjectNameTitle = new JLabel("ชื่อวิชา:");
        subjectNameTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(subjectNameTitle, gbc);
        gbc.gridx = 1;
        subjectNameLabel = new JLabel("<html><div style='width: 300px;'>" + subject.getSubjectName() + "</div></html>");
        subjectNameLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        mainPanel.add(subjectNameLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel creditsTitle = new JLabel("หน่วยกิต:");
        creditsTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(creditsTitle, gbc);
        gbc.gridx = 1;
        creditsLabel = new JLabel(String.valueOf(subject.getCredits()));
        creditsLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(creditsLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel instructorTitle = new JLabel("อาจารย์ผู้สอน:");
        instructorTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(instructorTitle, gbc);
        gbc.gridx = 1;
        instructorLabel = new JLabel(subject.getInstructor());
        instructorLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(instructorLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel prerequisiteTitle = new JLabel("วิชาบังคับ:");
        prerequisiteTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(prerequisiteTitle, gbc);
        gbc.gridx = 1;
        prerequisiteLabel = new JLabel(subject.getPrerequisiteId() == null ? 
                                      "ไม่มี" : subject.getPrerequisiteId());
        prerequisiteLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(prerequisiteLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel maxStudentsTitle = new JLabel("จำนวนที่รับได้:");
        maxStudentsTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(maxStudentsTitle, gbc);
        gbc.gridx = 1;
        maxStudentsLabel = new JLabel(subject.getMaxStudents() == -1 ? 
                                     "ไม่จำกัด" : String.valueOf(subject.getMaxStudents()));
        maxStudentsLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(maxStudentsLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel currentEnrolledTitle = new JLabel("ลงทะเบียนแล้ว:");
        currentEnrolledTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(currentEnrolledTitle, gbc);
        gbc.gridx = 1;
        currentEnrolledLabel = new JLabel(String.valueOf(subject.getCurrentEnrolled()));
        currentEnrolledLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(currentEnrolledLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        JLabel availableTitle = new JLabel("ที่ว่างเหลือ:");
        availableTitle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        mainPanel.add(availableTitle, gbc);
        gbc.gridx = 1;
        if (subject.getMaxStudents() == -1) {
            availableLabel = new JLabel("ไม่จำกัด");
            availableLabel.setForeground(Color.GREEN);
        } else {
            int available = subject.getMaxStudents() - subject.getCurrentEnrolled();
            availableLabel = new JLabel(String.valueOf(available));
            availableLabel.setForeground(available > 0 ? Color.GREEN : Color.RED);
        }
        availableLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        mainPanel.add(availableLabel, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        closeButton = new JButton("ปิด");
        closeButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(parent);
    }
}