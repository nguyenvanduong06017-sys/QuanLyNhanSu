/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.util.ArrayList;
import java.util.List;
import model.Department;
import model.Employee;
import model.Position;

/**
 *
 * @author Admin
 */
public class EmployeeRepository {
    private List <Employee> list = new ArrayList();
    public EmployeeRepository(){
        
        // PHONGF BAN
        Department d1 = new Department("PB01","IT");
        Department d2 = new Department("PB02","Ke Toan");
        Department d3 = new Department("PB03","Nhan Su");
        
        // Chuc vu
        Position p1 = new Position("CV01","Developer", 2000000.0);
        Position p2 = new Position("CV02","Tester", 3000000.0);
        Position p3 = new Position("CV03","Manager", 4000000.0);
        
        // NHAN VIEN MAC DINH
        list.add(new Employee("NV01","Nguyễn Văn Dương", true,3,d1,p1));
        list.add(new Employee("NV01","Nguyễn Văn Duy", true,3,d2,p2));
        list.add(new Employee("NV01","Nguyễn Văn Dung", true,3,d3,p3));
        list.add(new Employee("NV01","Nguyễn Văn Đức", true,3,d1,p2));
    }
        public List<Employee> getAll(){
            return list;
        }    
        public void add(Employee employee){
            list.add(employee);
        }
        public void remove(Employee employee){
            list.remove(employee);
        }
        public Employee findById(String id){
            for (Employee e : this.list){
                if (e.getIdEmp().equalsIgnoreCase(id)){
                    return e;
                }
            }
            return null;
        }
    
}
