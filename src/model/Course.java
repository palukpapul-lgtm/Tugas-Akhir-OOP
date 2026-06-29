package model;

public class Course {
    private int courseID;
    private String code;
    private String name;
    private int sks;
    private int semester;

    // 1. Constructor Kosong
    public Course() {}

    // 2. Overloading Constructor (Tambahkan ini untuk mengakomodasi data dummy / input baru tanpa ID)
    public Course(String code, String name, int sks, int semester) {
        this.code = code;
        this.name = name;
        this.sks = sks;
        this.semester = semester;
    }

    // 3. Constructor Lengkap (Untuk mengambil data dari database yang sudah punya ID)
    public Course(int courseID, String code, String name, int sks, int semester) {
        this.courseID = courseID;
        this.code = code;
        this.name = name;
        this.sks = sks;
        this.semester = semester;
    }

    // Getter dan Setter
    public int getCourseID() { return courseID; }
    public void setCourseID(int courseID) { this.courseID = courseID; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    @Override
    public String toString() {
        return this.name; 
    }
}