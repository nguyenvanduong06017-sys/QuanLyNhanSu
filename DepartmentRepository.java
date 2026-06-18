/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.util.ArrayList;
import java.util.List;
import model.Department;

/**
 *
 * @author Admin
 */
public class DepartmentRepository {
    private List<Department> listDeparment = new ArrayList<>();
    public DepartmentRepository(){
        listDeparment.add(new Department("PB01", "IT"));
        listDeparment.add(new Department("PB02", "Ke Toan"));
        listDeparment.add(new Department("PB03", "Nhan Su"));
    }
    public List<Department> getAll(){
        return this.listDeparment;
    }
}
