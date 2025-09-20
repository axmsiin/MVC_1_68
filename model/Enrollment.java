package model;

public class Enrollment {
    private String studentId;
    private String subjectId;
    private String grade; // null if not graded yet
    
    public Enrollment(String studentId, String subjectId, String grade) {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.grade = grade;
    }
    
    public Enrollment(String csvLine) {
        String[] parts = csvLine.split(",");
        this.studentId = parts[0];
        this.subjectId = parts[1];
        this.grade = parts[2].equals("null") ? null : parts[2];
    }
    
    public String toCsvLine() {
        return String.join(",", studentId, subjectId, grade == null ? "null" : grade);
    }
    
    public boolean hasGrade() {
        return grade != null && !grade.isEmpty();
    }
    
    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
}