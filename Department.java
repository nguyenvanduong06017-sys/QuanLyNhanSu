/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Admin
 */
public class Department {
    private String idDept;
    private String nameDeot;

    public Department() {
    }

    public Department(String idDept, String nameDeot) {
        this.idDept = idDept;
        this.nameDeot = nameDeot;
    }

    public String getIdDept() {
        return idDept;
    }

    public void setIdDept(String idDept) {
        this.idDept = idDept;
    }

    public String getNameDeot() {
        return nameDeot;
    }

    public void setNameDeot(String nameDeot) {
        this.nameDeot = nameDeot;
    }

    @Override
    public String toString() {
        return "Deparment{" + "idDept=" + idDept + ", nameDeot=" + nameDeot + '}';
    }

    
}
