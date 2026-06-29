/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

public class KRS {
    private int krsID;
    private String code;       // FK ke matakuliah
    private String nim;        // FK ke mahasiswa
    private String nidn;       // FK ke dosen
    private int semester;
    private double score;
    private String grade;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Relasi Objek (OOP)
    private Course course;
    private Student student;   // Pastikan kamu punya model Student
    private Lecturer lecturer;

    // Constructor Kosong
    public KRS() {}

    // Constructor untuk Insert Baru
    public KRS(String code, String nim, String nidn, int semester, double score) {
        this.code = code;
        this.nim = nim;
        this.nidn = nidn;
        this.semester = semester;
        this.score = score;
        this.grade = calculateGrade(score);
    }

    // Helper untuk hitung grade otomatis
    public String calculateGrade(double score) {
        if (score >= 85) return "A";
        if (score >= 75) return "B";
        if (score >= 60) return "C";
        return "D";
    }

    // Getters dan Setters
    public int getKrsID() { return krsID; }
    public void setKrsID(int krsID) { this.krsID = krsID; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNidn() { return nidn; }
    public void setNidn(String nidn) { this.nidn = nidn; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public double getScore() { return score; }
    public void setScore(double score) { 
        this.score = score; 
        this.grade = calculateGrade(score); 
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Lecturer getLecturer() { return lecturer; }
    public void setLecturer(Lecturer lecturer) { this.lecturer = lecturer; }
}
