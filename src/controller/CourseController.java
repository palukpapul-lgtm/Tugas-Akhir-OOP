/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CourseDAO;
import dao.CourseDAOImpl; // Sesuaikan jika penamaan berbeda
import model.Course;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CourseController {
    private final CourseDAO courseDAO;

    public CourseController() {
        this.courseDAO = new CourseDAOImpl();
    }

    // Mengisi data ke JTable view dengan fitur pagination
    public void populateTable(DefaultTableModel model, int limit, int offset) {
        model.setRowCount(0);
        List<Course> list = courseDAO.read(limit, offset);
        for (Course c : list) {
            model.addRow(new Object[]{
                c.getCourseID(), 
                c.getCode(), 
                c.getName(), 
                c.getSks(), 
                c.getSemester()
            });
        }
    }

    // Logika simpan data (Create / Update)
    public boolean saveCourse(int id, String code, String name, int sks, int semester) {
        Course course = new Course(id, code, name, sks, semester);
        if (id == -1) {
            return courseDAO.create(course);
        } else {
            return courseDAO.update(course);
        }
    }

    // Logika hapus data
    public boolean deleteCourse(int id) {
        return courseDAO.delete(id);
    }

    // Logika pencarian data
    public void searchTable(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        List<Course> list = courseDAO.searchByCode(keyword);
        for (Course c : list) {
            model.addRow(new Object[]{
                c.getCourseID(), c.getCode(), c.getName(), c.getSks(), c.getSemester()
            });
        }
    }
    
    public int getTotalPages(int limit) {
        int totalRecords = courseDAO.getTotalRecords();
        return (int) Math.ceil((double) totalRecords / limit);
    }
}