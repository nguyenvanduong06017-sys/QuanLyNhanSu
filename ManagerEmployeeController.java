/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.Scanner;
import service.ManagerEmployeeService;

/**
 *
 * @author Admin
 */
public class ManagerEmployeeController {
    private ManagerEmployeeService service = new ManagerEmployeeService();
    private Scanner sc = new Scanner(System.in);

    public void menu() {

        int chon;

        do {

            System.out.println("========== HE THONG QUAN LY NHAN SU ==========");
            System.out.println("1. Hien thi danh sach nhan vien");
            System.out.println("2. Xoa nhan vien theo ma");
            System.out.println("3. Hien thi luong theo ma");
            System.out.println("0. Thoat");
            System.out.print("Moi chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {

                case 1:
                    service.hienThi();
                    break;

                case 2:

                    System.out.print("Nhap ma can xoa: ");
                    String maXoa = sc.nextLine();

                    service.xoa(maXoa);

                    break;

                case 3:

                    System.out.print("Nhap ma nhan vien: ");
                    String ma = sc.nextLine();

                    service.hienThiLuong(ma);

                    break;

                case 0:
                    System.out.println("Tam biet!");
                    break;

                default:
                    System.out.println("Chon sai!");
            }

        } while (chon != 0);

    }

}
