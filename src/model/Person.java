/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Person {
    protected String idCard;
    public String name;

    // Constructor dengan Parameter
    public Person(String idCard, String name) {
        this.idCard = idCard;
        this.name = name;
    }

    // TAMBAHAN: Constructor Kosong agar 'super()' di Lecturer tidak merah!
    public Person() {
        // Biarkan kosong
    }

    // =========================================================================
    // GETTER & SETTER BERSIH (HAK AKSES PUBLIC DAN TANPA JEBAKAN EXCEPTION)
    // =========================================================================

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}