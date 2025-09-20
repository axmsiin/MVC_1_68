package model;

public class RegistrationWithoutMaxStudentsModel {
    private DatabaseManager dbManager;
    
    public RegistrationWithoutMaxStudentsModel() {
        this.dbManager = new DatabaseManager();
    }
    
    public ValidationResult validateRegistration(String studentId, String subjectId) {
        Subject subject = dbManager.getSubjectById(subjectId);
        
        if (subject == null) {
            return new ValidationResult(false, "ไม่พบรายวิชา");
        }
        
        // For subjects without max students limit, always allow registration
        return new ValidationResult(true, "สามารถลงทะเบียนได้ (ไม่จำกัดจำนวน)");
    }
}