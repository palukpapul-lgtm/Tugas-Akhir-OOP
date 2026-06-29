/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import model.KRS;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KrsDAO {

    // 1. CREATE (Tambah KRS)
    public boolean insert(KRS krs) {
       String sql = "INSERT INTO krs (code, nim, nidn, semester, score, grade, createdAt, updateAt) VALUES (?, ?, ?, ?, ?, ?, NOW(), NOW())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, krs.getCode());
            stmt.setString(2, krs.getNim());
            stmt.setString(3, krs.getNidn());
            stmt.setInt(4, krs.getSemester());
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. READ ALL
    public List<KRS> getAll() {
        List<String> list = new ArrayList<>();
        List<KRS> krsList = new ArrayList<>();
        String sql = "幕 SELECT * FROM krs"; // Kamu bisa gunakan INNER JOIN ke tabel mahasiswa/dosen/matakuliah jika ingin mengambil nama utuh
        String query = "SELECT * FROM krs";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                KRS krs = new KRS();
                krs.setKrsID(rs.getInt("krsID"));
                krs.setCode(rs.getString("code"));
                krs.setNim(rs.getString("nim"));
                krs.setNidn(rs.getString("nidn"));
                krs.setSemester(rs.getInt("semester"));
                krs.setScore(rs.getDouble("score"));
                krs.setGrade(rs.getString("grade"));
                krsList.add(krs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return krsList;
    }

    // 3. UPDATE (Ubah Nilai / Matkul)
    public boolean update(KRS krs) {
        String sql = "UPDATE krs SET code = ?, nim = ?, nidn = ?, semester = ?, score = ?, grade = ?, updateAt = NOW() WHERE krsID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, krs.getCode());
            stmt.setString(2, krs.getNim());
            stmt.setString(3, krs.getNidn());
            stmt.setInt(4, krs.getSemester());
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());
            stmt.setInt(7, krs.getKrsID());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. DELETE
    public boolean delete(int krsID) {
        String sql = "DELETE FROM krs WHERE krsID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, krsID);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<KRS> getWithPagination(int limit, int offset) {
    List<KRS> krsList = new ArrayList<>();
    String sql = "SELECT * FROM krs LIMIT ? OFFSET ?";
    try (Connection conn = DBConnection.getConnection(); // Sesuaikan nama kelas koneksimu
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, limit);
        stmt.setInt(2, offset);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                KRS krs = new KRS();
                krs.setKrsID(rs.getInt("krsID"));
                krs.setCode(rs.getString("code"));
                krs.setNim(rs.getString("nim"));
                krs.setNidn(rs.getString("nidn"));
                krs.setSemester(rs.getInt("semester"));
                krs.setScore(rs.getDouble("score"));
                krs.setGrade(rs.getString("grade"));
                krsList.add(krs);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return krsList;
}
}