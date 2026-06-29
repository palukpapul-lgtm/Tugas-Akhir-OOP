
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

public class StudentDAO {
    private Connection connection;

    public StudentDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    // 1. Create Data
    public int create(Student student){
        try{
            String sql = "INSERT INTO students (cardID, NIM, name, studyProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getStudyProgram());
            stmt.executeUpdate();
            return 1;
        }catch(SQLException e){
            e.printStackTrace(); 
            return 0;
        }
    }
    
    // 2. Read Data (Semua Data)
    public List<Student> getStudent(){
        List<Student> students = new ArrayList<>();
        try{
            String sql = "SELECT * FROM students";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                String cardID = rs.getString("cardID");
                String NIM = rs.getString("NIM");
                String name = rs.getString("name");
                String studyProgram = rs.getString("studyProgram");
                
                students.add(new Student(cardID, name, NIM, studyProgram));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return students;
    }
    
    // 3. Update Data Berdasarkan NIM (Menyelaraskan controller bawaanmu)
    public int update(Student student, String nim) {
        try {
            String sql = "UPDATE students SET cardID=?, name=?, studyProgram=? WHERE NIM=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getStudyProgram());
            stmt.setString(4, nim);
            return stmt.executeUpdate(); // Mengembalikan jumlah baris terupdate
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    // 4. Delete Data Berdasarkan NIM
    public int delete(String nim){
        try{
            String sql = "DELETE FROM students WHERE NIM=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nim);
            
            int rowsAffected = stmt.executeUpdate(); 
            return rowsAffected;
        } catch(SQLException e){
            e.printStackTrace();
            return 0;
        }
    }

    // 5. Fitur Baru: Pencarian + Pagination Terintegrasi
    public List<Student> searchAndPaginate(String keyword, int limit, int offset) {
    List<Student> students = new ArrayList<>();
    String sql;
    PreparedStatement stmt = null;
    
    try {
        // Cek apakah keyword benar-benar kosong atau tidak
        if (keyword == null || keyword.trim().isEmpty()) {
            // Jika kosong, ambil semua tanpa WHERE LIKE agar data PASTI keluar
            sql = "SELECT * FROM students LIMIT ? OFFSET ?";
            stmt = connection.prepareStatement(sql);
            stmt.setInt(1, limit);
            stmt.setInt(2, offset);
        } else {
            // Jika ada isinya, baru gunakan filter pencarian
            sql = "SELECT * FROM students WHERE name LIKE ? OR NIM LIKE ? LIMIT ? OFFSET ?";
            stmt = connection.prepareStatement(sql);
            String searchPattern = "%" + keyword.trim() + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setInt(3, limit);
            stmt.setInt(4, offset);
        }
        
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            String cardID = rs.getString("cardID");
            String NIM = rs.getString("NIM");
            String name = rs.getString("name");
            String studyProgram = rs.getString("studyProgram");
            
            students.add(new Student(cardID, name, NIM, studyProgram));
        }
    } catch (SQLException e) {
        System.out.println("Error pada searchAndPaginate: " + e.getMessage());
        e.printStackTrace();
    }
    return students;
}

    // 6. Fitur Baru: Hitung total data berdasarkan filter cari (Untuk hitung halaman total)
   public int getTotalCount(String keyword) {
    int total = 0;
    String sql;
    PreparedStatement stmt = null;
    try {
        if (keyword == null || keyword.trim().isEmpty()) {
            sql = "SELECT COUNT(*) FROM students";
            stmt = connection.prepareStatement(sql);
        } else {
            sql = "SELECT COUNT(*) FROM students WHERE name LIKE ? OR NIM LIKE ?";
            stmt = connection.prepareStatement(sql);
            String searchPattern = "%" + keyword.trim() + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
        }
        
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            total = rs.getInt(1);
        }
    } catch (SQLException e) {
        System.out.println("Error pada getTotalCount: " + e.getMessage());
        e.printStackTrace();
    }
    return total;
}

    // Method sisa yang tidak terpakai
    public int update(Student student, int id){
        throw new UnsupportedOperationException("Gunakan update berbasis NIM.");
    }
    public int delete(int id) {
        throw new UnsupportedOperationException("Gunakan delete berbasis NIM.");
    }
}