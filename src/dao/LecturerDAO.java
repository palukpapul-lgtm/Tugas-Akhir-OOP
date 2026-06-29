package dao;

import config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Lecturer;

public class LecturerDAO {

    public LecturerDAO() {
        
    }

    // CREATE: Menambah data dosen baru
   public boolean insertLecturer(Lecturer l) {
    // Memasukkan data ke kolom yang sesuai di database. updateAt otomatis terisi waktu sekarang via NOW()
    String query = "INSERT INTO lecturer (cardID, name, nidn, expertise, updateAt) VALUES (?, ?, ?, ?, NOW())";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        
        ps.setString(1, l.getIdCard());
        ps.setString(2, l.getName());
        ps.setString(3, l.getNidn());
        ps.setString(4, l.getExpertise());
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error Insert Lecturer: " + e.getMessage());
        return false;
    }
}

    // READ: Mengambil semua data dosen
    public List<Lecturer> getAllLecturers() {
    List<Lecturer> list = new ArrayList<>();
    String query = "SELECT * FROM lecturer"; // Menggunakan nama tabel 'lecturer' yang benar
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            Lecturer l = new Lecturer(
                rs.getInt("lectureID"),      // Sesuai DB
                rs.getString("cardID"),     // Sesuai DB (cardID)
                rs.getString("name"),       // Sesuai DB
                rs.getString("nidn"),       // Sesuai DB
                rs.getString("expertise")   // Sesuai DB
            );
            list.add(l);
        }
    } catch (SQLException e) {
        System.out.println("Error Get All Lecturer: " + e.getMessage());
    }
    return list;
}

    // UPDATE: Memperbarui data dosen berdasarkan ID internal (lectureID)
    public boolean updateLecturer(Lecturer l) {
    // Mengubah nama kolom menjadi cardID dan updateAt sesuai struktur phpMyAdmin kamu
    String query = "UPDATE lecturer SET cardID = ?, name = ?, nidn = ?, expertise = ?, updateAt = NOW() WHERE lectureID = ?";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        
        ps.setString(1, l.getIdCard());
        ps.setString(2, l.getName());
        ps.setString(3, l.getNidn());
        ps.setString(4, l.getExpertise());
        ps.setInt(5, l.getLectureID());
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error Update Lecturer: " + e.getMessage());
        return false;
    }
}

    // DELETE: Menghapus data dosen berdasarkan ID internal
    public boolean deleteLecturer(int lectureID) {
        String query = "DELETE FROM lecturer WHERE lectureID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, lectureID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Delete Lecturer: " + e.getMessage());
            return false;
        }
    }
    
    public List<Lecturer> searchLecturers(String keyword) {
    List<Lecturer> list = new ArrayList<>();
    // Mencari data yang namanya atau NIDN-nya mirip dengan keyword
    String query = "SELECT * FROM lecturer WHERE name LIKE ? OR nidn LIKE ?";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Lecturer l = new Lecturer(
                    rs.getInt("lectureID"),
                    rs.getString("cardID"),
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                );
                list.add(l);
            }
        }
    } catch (SQLException e) {
        System.out.println("Error Search Lecturer: " + e.getMessage());
    }
    return list;
}

   public LecturerDAO(Lecturer l) {
        String query = "INSERT INTO lecturer (cardID, name, nidn, expertise, createdAt, updatedAt) VALUES (?, ?, ?, ?, NOW(), NOW())";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, l.getIdCard());
            ps.setString(2, l.getName());
            ps.setString(3, l.getNidn());
            ps.setString(4, l.getExpertise());
            
            
        } catch (SQLException e) {
            System.out.println("Error Insert Lecturer: " + e.getMessage());
        }
    }
}