/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Lecturer extends Person {

    private int lectureID; // Tambahan untuk mencocokkan Primary Key Auto Increment di DB
    private String nidn;
    private String expertise;

    // Constructor Utama (Digunakan saat mengambil data dari Database)
    public Lecturer(int lectureID,
                    String idCard,
                    String name,
                    String nidn,
                    String expertise) {

        super(idCard, name); // Memanggil constructor dari parent class (Person)
        this.lectureID = lectureID;
        this.nidn = nidn;
        this.expertise = expertise;
    }

    // Constructor Alternatif (Digunakan saat input data baru yang belum punya ID)
    public Lecturer(String idCard, String name, String nidn, String expertise) {
        super(idCard, name);
        this.nidn = nidn;
        this.expertise = expertise;
    }

    public Lecturer() {
        super(); 
    }

    @Override
    public String toString() {
        return this.getName(); // Menggunakan getter agar lebih aman mengambil data nama
    }

    // ==========================================
    // GETTER DAN SETTER (SUDAH DIPERBAIKI)
    // ==========================================

    public int getLectureID() {
        return lectureID;
    }

    public void setLectureID(int lectureID) {
        this.lectureID = lectureID;
    }

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    // Mengambil nilai dari kelas induk (Person) menggunakan super keyword jika variabel bertipe protected/public,
    // atau jika di Person sudah ada getter-nya tinggal panggil langsung.
    public String getIdCard() {
        return super.getIdCard(); 
    }

    public String getName() {
        return super.getName();
    }

    // MEMPERBAIKI UNSUPPORTED OPERATION EXCEPTION
    public void setIdCard(String cardID) {
        super.setIdCard(cardID); 
    }

    public void setName(String name) {
        super.setName(name);
    }
    
    
}