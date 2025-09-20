package model;

public class Subject {
    private String subjectId;
    private String subjectName;
    private int credits;
    private String instructor;
    private String prerequisiteId;
    private int maxStudents; // -1 for unlimited
    private int currentEnrolled;
    
    public Subject(String subjectId, String subjectName, int credits, String instructor,
                   String prerequisiteId, int maxStudents, int currentEnrolled) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.credits = credits;
        this.instructor = instructor;
        this.prerequisiteId = prerequisiteId;
        this.maxStudents = maxStudents;
        this.currentEnrolled = currentEnrolled;
    }
    
    public Subject(String csvLine) {
        String[] parts = csvLine.split(",");
        this.subjectId = parts[0];
        this.subjectName = parts[1];
        this.credits = Integer.parseInt(parts[2]);
        this.instructor = parts[3];
        this.prerequisiteId = parts[4].equals("null") ? null : parts[4];
        this.maxStudents = Integer.parseInt(parts[5]);
        this.currentEnrolled = Integer.parseInt(parts[6]);
    }
    
    public String toCsvLine() {
        return String.join(",", subjectId, subjectName, String.valueOf(credits),
                          instructor, prerequisiteId == null ? "null" : prerequisiteId,
                          String.valueOf(maxStudents), String.valueOf(currentEnrolled));
    }
    
    public boolean hasSpaceAvailable() {
        return maxStudents == -1 || currentEnrolled < maxStudents;
    }
    
    public boolean hasPrerequisite() {
        return prerequisiteId != null && !prerequisiteId.isEmpty();
    }
    
    // Getters and Setters
    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public String getPrerequisiteId() { return prerequisiteId; }
    public void setPrerequisiteId(String prerequisiteId) { this.prerequisiteId = prerequisiteId; }
    public int getMaxStudents() { return maxStudents; }
    public void setMaxStudents(int maxStudents) { this.maxStudents = maxStudents; }
    public int getCurrentEnrolled() { return currentEnrolled; }
    public void setCurrentEnrolled(int currentEnrolled) { this.currentEnrolled = currentEnrolled; }
}
