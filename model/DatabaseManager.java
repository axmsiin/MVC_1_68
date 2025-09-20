package model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class DatabaseManager {
    private static final String STUDENTS_FILE = "students.csv";
    private static final String SUBJECTS_FILE = "subjects.csv";
    private static final String ENROLLMENTS_FILE = "enrollments.csv";
    
    private List<Student> students;
    private List<Subject> subjects;
    private List<Enrollment> enrollments;
    
    public DatabaseManager() {
        loadData();
    }
    
    private void loadData() {
        loadStudents();
        loadSubjects();
        loadEnrollments();
    }
    
    private void loadStudents() {
        students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new FileInputStream(STUDENTS_FILE), "UTF-8"))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                students.add(new Student(line));
            }
        } catch (IOException e) {
            // If file doesn't exist, create sample data
            createSampleStudents();
            saveStudents();
        }
    }
    
    private void loadSubjects() {
        subjects = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new FileInputStream(SUBJECTS_FILE), "UTF-8"))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                subjects.add(new Subject(line));
            }
        } catch (IOException e) {
            // If file doesn't exist, create sample data
            createSampleSubjects();
            saveSubjects();
        }
    }
    
    private void loadEnrollments() {
        enrollments = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ENROLLMENTS_FILE))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                enrollments.add(new Enrollment(line));
            }
        } catch (IOException e) {
            // If file doesn't exist, create empty list
            enrollments = new ArrayList<>();
            saveEnrollments();
        }
    }
    
    public void saveStudents() {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(STUDENTS_FILE), "UTF-8"))) {
            pw.println("studentId,prefix,firstName,lastName,birthDate,currentSchool,email");
            for (Student student : students) {
                pw.println(student.toCsvLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void saveSubjects() {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(SUBJECTS_FILE), "UTF-8"))) {
            pw.println("subjectId,subjectName,credits,instructor,prerequisiteId,maxStudents,currentEnrolled");
            for (Subject subject : subjects) {
                pw.println(subject.toCsvLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void saveEnrollments() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ENROLLMENTS_FILE))) {
            pw.println("studentId,subjectId,grade");
            for (Enrollment enrollment : enrollments) {
                pw.println(enrollment.toCsvLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void createSampleStudents() {
        students = Arrays.asList(
            new Student("69001001", "นาย", "สมชาย", "ใจดี", LocalDate.of(2009, 3, 15), "โรงเรียนดรุณากาญจนบุรี", "somchai@email.com"),
            new Student("69001002", "นางสาว", "สมหญิง", "รักเรียน", LocalDate.of(2009, 7, 22), "โรงเรียนกาญจนาภิเษกวิทยาลัย", "somying@email.com"),
            new Student("69001003", "นาย", "วิทยา", "ชาญฉลาด", LocalDate.of(2010, 11, 8), "โรงเรียนราชวินิตบางแก้ว", "wittaya@email.com"),
            new Student("69001004", "นางสาว", "อารี", "เก่งเก้า", LocalDate.of(2008, 1, 30), "โรงเรียนเทพศิรินทร์", "aree@email.com"),
            new Student("69001005", "นาย", "พงษ์ศักดิ์", "มั่นใจ", LocalDate.of(2007, 9, 12), "โรงเรียนมหิดลวิทยานุสรณ์", "pongsak@email.com"),
            new Student("69001006", "นางสาว", "นิรมล", "สุขใส", LocalDate.of(2008, 5, 18), "โรงเรียนจุฬาภรณราชวิทยาลัย", "niramal@email.com"),
            new Student("69001007", "นาย", "ชาคริต", "ขยันหา", LocalDate.of(2009, 12, 25), "โรงเรียนกรุงเทพคริสเตียนวิทยาลัย", "chakrit@email.com"),
            new Student("69001008", "นางสาว", "สุวิมล", "เรียนเก่ง", LocalDate.of(2010, 4, 3), "โรงเรียนสตรีวิทยา 2", "suwimal@email.com"),
            new Student("69001009", "นาย", "ธนกร", "ปัญญาดี", LocalDate.of(2009, 8, 14), "โรงเรียนเตรียมอุดมศึกษา", "thanakorn@email.com"),
            new Student("69001010", "นางสาว", "วรรณา", "ใฝ่หา", LocalDate.of(2007, 6, 27), "โรงเรียนสตรีวิทยา", "wanna@email.com"),
            new Student("69001011", "นาย", "ปฏิภาณ", "เฉียบแหลม", LocalDate.of(2008, 10, 19), "โรงเรียนธีรกิติยาภา", "patipan@email.com"),
            new Student("69001012", "นางสาว", "สุรีย์", "แสงสี", LocalDate.of(2006, 2, 11), "โรงเรียนราชินีบึงกาฬ", "suree@email.com")
        );
    }
    
    private void createSampleSubjects() {
        subjects = Arrays.asList(
            new Subject("90690001", "ภาษาไทยเพื่อการสื่อสาร", 3, "ผศ.ดร.สมพร จันทร์เจ้า", null, 50, 0),
            new Subject("90690002", "ภาษาอังกฤษเพื่อการสื่อสาร", 3, "อาจารย์จอห์น สมิธ", null, 45, 0),
            new Subject("90690003", "คณิตศาสตร์พื้นฐาน", 3, "รศ.ดร.วิชญ์ ชาญคณิต", null, 60, 0),
            new Subject("90690004", "วิทยาศาสตร์และเทคโนโลยี", 3, "ผศ.ดร.สุดา วิทย์วิสัย", null, 40, 0),
            new Subject("05500101", "การเขียนโปรแกรมเบื้องต้น", 3, "ผศ.ดร.ณัฐพล โค้ดดี", "05500101", 35, 0),
            new Subject("05500201", "โครงสร้างข้อมูลและอัลกอริทึม", 3, "รศ.ดร.อัลกอร์ ริธึม", null, 30, 0),
            new Subject("05500301", "วิศวกรรมซอฟต์แวร์", 3, "ผศ.ดร.ซอฟต์ แวร์ดี", null, 25, 0),
            new Subject("05500401", "ฐานข้อมูล", 3, "อาจารย์ดาต้า เบส", null, 30, 0),
            new Subject("05500501", "ปัญญาประดิษฐ์", 3, "ผศ.ดร.เอไอ สมาร์ท", null, 20, 0),
            new Subject("05500102", "คณิตศาสตร์ดิสครีต", 3, "รศ.ดร.ดิส ครีต", null, 40, 0),
            new Subject("05500103", "สถิติและความน่าจะเป็น", 3, "ผศ.ดร.สถิติ น่าจะ", null, 35, 0),
            new Subject("05500601", "การพัฒนาเว็บแอปพลิเคชัน", 3, "อาจารย์เว็บ เดฟ", null, -1, 0)
        );
    }
    
    // Getters
    public List<Student> getAllStudents() { return new ArrayList<>(students); }
    public List<Subject> getAllSubjects() { return new ArrayList<>(subjects); }
    public List<Enrollment> getAllEnrollments() { return new ArrayList<>(enrollments); }
    
    public Student getStudentById(String studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst().orElse(null);
    }
    
    public Subject getSubjectById(String subjectId) {
        return subjects.stream()
                .filter(s -> s.getSubjectId().equals(subjectId))
                .findFirst().orElse(null);
    }
    
    public List<Subject> getAvailableSubjectsForStudent(String studentId) {
        Set<String> enrolledSubjects = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .map(Enrollment::getSubjectId)
                .collect(Collectors.toSet());
        
        return subjects.stream()
                .filter(s -> !enrolledSubjects.contains(s.getSubjectId()))
                .collect(Collectors.toList());
    }
    
    public List<Enrollment> getStudentEnrollments(String studentId) {
        return enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }
    
    public boolean hasCompletedPrerequisite(String studentId, String prerequisiteId) {
        if (prerequisiteId == null) return true;
        
        return enrollments.stream()
                .anyMatch(e -> e.getStudentId().equals(studentId) &&
                              e.getSubjectId().equals(prerequisiteId) &&
                              e.hasGrade());
    }
    
    public boolean enrollStudent(String studentId, String subjectId) {
        Student student = getStudentById(studentId);
        Subject subject = getSubjectById(subjectId);
        
        if (student == null || subject == null) return false;
        
        // Check age requirement
        if (student.getAge() < 15) return false;
        
        // Check if already enrolled
        boolean alreadyEnrolled = enrollments.stream()
                .anyMatch(e -> e.getStudentId().equals(studentId) && 
                              e.getSubjectId().equals(subjectId));
        if (alreadyEnrolled) return false;
        
        // Check prerequisite
        if (subject.hasPrerequisite() && 
            !hasCompletedPrerequisite(studentId, subject.getPrerequisiteId())) {
            return false;
        }
        
        // Check capacity
        if (subject.getMaxStudents() != -1 && 
            subject.getCurrentEnrolled() >= subject.getMaxStudents()) {
            return false;
        }
        
        // Enroll student
        enrollments.add(new Enrollment(studentId, subjectId, null));
        subject.setCurrentEnrolled(subject.getCurrentEnrolled() + 1);
        
        saveEnrollments();
        saveSubjects();
        return true;
    }
    
    public boolean addGrade(String studentId, String subjectId, String grade) {
        Enrollment enrollment = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) && 
                            e.getSubjectId().equals(subjectId))
                .findFirst().orElse(null);
        
        if (enrollment != null) {
            enrollment.setGrade(grade);
            saveEnrollments();
            return true;
        }
        return false;
    }
}