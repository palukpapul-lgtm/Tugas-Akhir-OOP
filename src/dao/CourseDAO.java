/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Course;
import java.util.List;

public interface CourseDAO {
    boolean create(Course course);
    List<Course> read(int limit, int offset); 
    List<Course> getAll(); // <-- Tambahkan method ini untuk mengambil semua data tanpa batasan
    boolean update(Course course);
    boolean delete(int courseID);
    List<Course> searchByCode(String code);
    int getTotalRecords(); 
}