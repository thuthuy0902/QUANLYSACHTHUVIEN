package Baitapsach.Quanlysach;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Sach> danhSach = new ArrayList<>();

        // Nhap sach giao khoa
        System.out.print("Nhap so sach giao khoa: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap sach giao khoa thu " + (i + 1));

            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap(sc);

            danhSach.add(sgk);
        }

        // Nhap sach tham khao
        System.out.print("\nNhap so sach tham khao: ");
        int m = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < m; i++) {
            System.out.println("\nNhap sach tham khao thu " + (i + 1));

            SachThamKhao stk = new SachThamKhao();
            stk.nhap(sc);

            danhSach.add(stk);
        }

        // Xuat danh sach sach
        System.out.println("\n===== DANH SACH SACH =====");

        double tongTien = 0;

        for (Sach s : danhSach) {
            s.xuat();

            System.out.println("----------------------");

            tongTien += s.tinhThanhTien();
        }

        // Tinh tong tien tat ca sach
        System.out.println("\nTong tien tat ca sach trong thu vien: " + tongTien);

        sc.close();
    }
}