/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection; // Sesuaikan dengan class koneksimu
import model.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAOImpl implements CourseDAO {
    
    @Override
    public boolean create(Course course) {
        String sql = "INSERT INTO courses (code, name, sks, semester, createdAt, updatedAt) VALUES (?, ?, ?, ?, NOW(), NOW())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCode());
            ps.setString(2, course.getName());
            ps.setInt(3, course.getSks());
            ps.setInt(4, course.getSemester());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Course> read(int limit, int offset) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses LIMIT ? OFFSET ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getInt("courseID"),
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean update(Course course) {
        String sql = "UPDATE courses SET code = ?, name = ?, sks = ?, semester = ?, updatedAt = NOW() WHERE courseID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCode());
            ps.setString(2, course.getName());
            ps.setInt(3, course.getSks());
            ps.setInt(4, course.getSemester());
            ps.setInt(5, course.getCourseID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int courseID) {
        String sql = "DELETE FROM courses WHERE courseID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Course> searchByCode(String code) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE code LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + code + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getInt("courseID"),
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getInt("sks"),
                    rs.getString("semester") != null ? rs.getInt("semester") : 0
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotalRecords() {
        String sql = "SELECT COUNT(*) FROM courses";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    @Override
public List<Course> getAll() {
    List<Course> list = new ArrayList<>();
    String sql = "SELECT * FROM courses"; // Mengambil seluruh baris data matakuliah
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            list.add(new Course(
                rs.getInt("courseID"),
                rs.getString("code"),
                rs.getString("name"),
                rs.getInt("sks"),
                rs.getInt("semester")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
}