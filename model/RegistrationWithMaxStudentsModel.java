package model;

// import java.util.List;

public class RegistrationWithMaxStudentsModel {
    private DatabaseManager dbManager;
    
    public RegistrationWithMaxStudentsModel() {
        this.dbManager = new DatabaseManager();
    }
    
    public ValidationResult validateRegistration(String studentId, String subjectId) {
        Subject subject = dbManager.getSubjectById(subjectId);
        
        if (subject == null) {
            return new ValidationResult(false, "ไม่พบรายวิชา");
        }
        
        if (subject.getMaxStudents() != -1 && subject.getCurrentEnrolled() >= subject.getMaxStudents()) {
            return new ValidationResult(false, "รายวิชาเต็มแล้ว ไม่สามารถลงทะเบียนได้");
        }
        
        return new ValidationResult(true, "สามารถลงทะเบียนได้");
    }
}
