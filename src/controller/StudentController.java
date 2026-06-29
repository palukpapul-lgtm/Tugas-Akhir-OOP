/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Student;
import dao.StudentDAO;

/**
 *
 * @author Abhitama
 */
public class StudentController {
    private final StudentDAO studentDAO = new StudentDAO();

    public int create(Student student) {
        return studentDAO.create(student);
    }

    public List<Student> getStudent() {
        return studentDAO.getStudent();
    }
    
    public int update(Student student, String nim) {
        return studentDAO.update(student, nim);
    }

    public int delete(String nim) {
        return studentDAO.delete(nim);
    } 

    // Mengambil data spesifik halaman dan filter kata kunci tertentu
    public List<Student> getStudentPage(String keyword, int page, int limit) {
        int offset = (page - 1) * limit;
        return studentDAO.searchAndPaginate(keyword, limit, offset);
    }

    // Mendapatkan total halaman maksimal yang tersedia
    public int getMaxPage(String keyword, int limit) {
        int totalData = studentDAO.getTotalCount(keyword);
        return (int) Math.ceil((double) totalData / limit);
    }
}