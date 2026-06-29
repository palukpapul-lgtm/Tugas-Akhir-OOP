package controller;

import dao.LecturerDAO;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.Lecturer;

public class LecturerController {
    private final LecturerDAO lecturerDAO;

    public LecturerController() {
        this.lecturerDAO = new LecturerDAO();
    }

    // Mengisi data ke JTable di Form
    public void populateTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0); // Reset tabel agar tidak duplikat
        List<Lecturer> list = lecturerDAO.getAllLecturers();
        
        for (Lecturer l : list) {
            Object[] row = {
                l.getLectureID(), // Kolom ID (Indeks 0)
                l.getIdCard(),    // Kolom Card ID (Indeks 1)
                l.getName(),      // Kolom Nama (Indeks 2)
                l.getNidn(),      // Kolom NIDN (Indeks 3)
                l.getExpertise()  // Kolom Status/Expertise (Indeks 4)
            };
            tableModel.addRow(row);
        }
    }

    // Menjembatani fungsi Tambah
    public boolean addLecturer(String cardID, String name, String nidn, String expertise) {
        Lecturer l = new Lecturer(cardID, name, nidn, expertise);
        return lecturerDAO.insertLecturer(l);
    }

    public void searchTable(DefaultTableModel tableModel, String keyword) {
    tableModel.setRowCount(0);
    List<Lecturer> list = lecturerDAO.searchLecturers(keyword);
    
    for (Lecturer l : list) {
        Object[] row = {
            l.getLectureID(),
            l.getIdCard(),
            l.getName(),
            l.getNidn(),
            l.getExpertise()
        };
        tableModel.addRow(row);
    }
}
    // Menjembatani fungsi Ubah / Update (SUDAH DIPERBAIKI)
    public boolean modifyLecturer(int selectedLectureID, String cardID, String name, String nidn, String expertise) {
        Lecturer l = new Lecturer();
        l.setLectureID(selectedLectureID);
        l.setIdCard(cardID);
        l.setName(name);
        l.setNidn(nidn);
        l.setExpertise(expertise);
        return lecturerDAO.updateLecturer(l); // Pastikan di LecturerDAO nama methodnya updateLecturer
    }

    // Menjembatani fungsi Hapus / Delete (TAMBAHAN BARU)
    public boolean removeLecturer(int selectedLectureID) {
        return lecturerDAO.deleteLecturer(selectedLectureID); // Pastikan di LecturerDAO nama methodnya deleteLecturer
    }
}