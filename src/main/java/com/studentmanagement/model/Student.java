package com.studentmanagement.model;

/**
 * Represents a Student entity with encapsulated personal and academic details.
 */
public class Student {

    private int studentId;
    private String studentName;
    private String email;
    private String phoneNumber;
    private String course;
    private String department;
    private int yearOfStudy;

    /**
     * Default no-argument constructor.
     */
    public Student() {
    }

    /**
     * Parameterized constructor without studentId (used when creating a new student,
     * as the repository generates the ID automatically).
     */
    public Student(String studentName, String email, String phoneNumber,
                   String course, String department, int yearOfStudy) {
        this.studentName = studentName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
    }

    /**
     * Full parameterized constructor including studentId.
     */
    public Student(int studentId, String studentName, String email, String phoneNumber,
                   String course, String department, int yearOfStudy) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
    }

    /**
     * Copy constructor used for defensive copying in the repository layer.
     */
    public Student(Student other) {
        this.studentId = other.studentId;
        this.studentName = other.studentName;
        this.email = other.email;
        this.phoneNumber = other.phoneNumber;
        this.course = other.course;
        this.department = other.department;
        this.yearOfStudy = other.yearOfStudy;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }

    @Override
    public String toString() {
        return String.format(
                "Student [ID=%d, Name='%s', Email='%s', Phone='%s', Course='%s', Department='%s', Year=%d]",
                studentId, studentName, email, phoneNumber, course, department, yearOfStudy
        );
    }
}
