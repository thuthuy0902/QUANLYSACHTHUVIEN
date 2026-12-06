import java.util.ArrayList;
import java.util.Scanner;

// LOP CHA SACH
class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    // Ham nhap thong tin chung
    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();

        System.out.print("Nhap ngay nhap (dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    // Ham hien thi thong tin chung
    public void xuat() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }

    // Ham tinh thanh tien
    public double thanhTien() {
        return 0;
    }
}

// LOP SACH GIAO KHOA KE THUA SACH
class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    // Ham nhap sach giao khoa
    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Nhap tinh trang (moi/cu): ");
        tinhTrang = sc.nextLine();
    }

    // Ham tinh thanh tien sach giao khoa
    @Override
    public double thanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    // Ham xuat sach giao khoa
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + thanhTien());
        System.out.println("---------------------------");
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
}

// LOP SACH THAM KHAO KE THUA SACH
class SachThamKhao extends Sach {
    private double thue;

    // Ham nhap sach tham khao
    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    // Ham tinh thanh tien sach tham khao
    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }

    // Ham xuat sach tham khao
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + thanhTien());
        System.out.println("---------------------------");
    }

    // Ham lay don gia
    public double getDonGia() {
        return donGia;
    }
}

// LOP TEST
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSach = new ArrayList<>();

        int n;

        System.out.print("Nhap so luong sach: ");
        n = Integer.parseInt(sc.nextLine());

        // NHAP DANH SACH SACH
        for (int i = 0; i < n; i++) {
            System.out.println("\n===== NHAP SACH THU " + (i + 1) + " =====");

            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");

            int chon = Integer.parseInt(sc.nextLine());

            if (chon == 1) {
                SachGiaoKhoa sgk = new SachGiaoKhoa();
                sgk.nhap(sc);
                danhSach.add(sgk);
            } else if (chon == 2) {
                SachThamKhao stk = new SachThamKhao();
                stk.nhap(sc);
                danhSach.add(stk);
            } else {
                System.out.println("Loai sach khong hop le!");
                i--;
            }
        }

        // XUAT DANH SACH SACH
        System.out.println("\n===== DANH SACH TAT CA CAC LOAI SACH =====");

        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println("\nThong tin sach thu " + (i + 1));
            danhSach.get(i).xuat();
        }

        // TINH TONG THANH TIEN TUNG LOAI
        double tongSGK = 0;
        double tongSTK = 0;

        // TINH TRUNG BINH CONG DON GIA SACH THAM KHAO
        double tongDonGia = 0;
        int dem = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.thanhTien();
            }

            if (s instanceof SachThamKhao) {
                tongSTK += s.thanhTien();

                SachThamKhao stk = (SachThamKhao) s;
                tongDonGia += stk.getDonGia();
                dem++;
            }
        }

        System.out.println("\n===== KET QUA THONG KE =====");

        System.out.println("Tong thanh tien sach giao khoa: " + tongSGK);

        System.out.println("Tong thanh tien sach tham khao: " + tongSTK);

        if (dem > 0) {
            System.out.println("Trung binh cong don gia sach tham khao: "
                    + (tongDonGia / dem));
        } else {
            System.out.println("Khong co sach tham khao!");
        }

        // XUAT SACH GIAO KHOA CUA NHA XUAT BAN X
        System.out.println("\n===== SACH GIAO KHOA CUA NHA XUAT BAN X =====");

        boolean timThay = false;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                SachGiaoKhoa sgk = (SachGiaoKhoa) s;

                if (sgk.getNhaXuatBan().equalsIgnoreCase("X")) {
                    sgk.xuat();
                    timThay = true;
                }
            }
        }

        if (!timThay) {
            System.out.println("Khong co sach giao khoa cua nha xuat ban X!");
        }

        sc.close();
    }
}