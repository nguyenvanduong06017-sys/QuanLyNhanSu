package service;

import java.util.List;
import model.Employee;
import repository.EmployeeRepository;

public class ManagerEmployeeService {

    private EmployeeRepository repository = new EmployeeRepository();

    public List<Employee> getAll() {
        return repository.getAll();
    }

    public void hienThi() {
        for (Employee e : repository.getAll()) {
            System.out.println(e);
        }
    }

    public void them(Employee employee) {
        repository.add(employee);
    }

    public Employee timTheoMa(String ma) {
        return repository.findById(ma);
    }

    public void xoa(String ma) {
        Employee e = repository.findById(ma);

        if (e != null) {
            repository.remove(e);
            System.out.println("Xoa thanh cong!");
        } else {
            System.out.println("Khong tim thay ma nhan vien!");
        }
    }

    public void hienThiLuong(String ma) {
        Employee e = repository.findById(ma);

        if (e != null) {
            System.out.println("Nhan vien: " + e.getNameEmp());
            System.out.println("Luong: " + e.calculateSalary());
        } else {
            System.out.println("Khong tim thay nhan vien!");
        }
    }
}