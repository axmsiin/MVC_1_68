package model;

import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
import java.time.Period;

public class Student {
    private String studentId;
    private String prefix;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String currentSchool;
    private String email;
    
    public Student(String studentId, String prefix, String firstName, String lastName,
                   LocalDate birthDate, String currentSchool, String email) {
        this.studentId = studentId;
        this.prefix = prefix;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.currentSchool = currentSchool;
        this.email = email;
    }
    
    public Student(String csvLine) {
        String[] parts = csvLine.split(",");
        this.studentId = parts[0];
        this.prefix = parts[1];
        this.firstName = parts[2];
        this.lastName = parts[3];
        this.birthDate = LocalDate.parse(parts[4]);
        this.currentSchool = parts[5];
        this.email = parts[6];
    }
    
    public String toCsvLine() {
        return String.join(",", studentId, prefix, firstName, lastName,
                          birthDate.toString(), currentSchool, email);
    }
    
    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    
    public String getFullName() {
        return prefix + firstName + " " + lastName;
    }
    
    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getPrefix() { return prefix; }
    public void setPrefix(String prefix) { this.prefix = prefix; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getCurrentSchool() { return currentSchool; }
    public void setCurrentSchool(String currentSchool) { this.currentSchool = currentSchool; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
