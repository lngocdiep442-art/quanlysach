import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Them Sach Giao Khoa");
            System.out.println("2. Them Sach Tham Khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Cap nhat so luong sach");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke thanh tien & trung binh don gia STK");
            System.out.println("8. Xuat Sach Giao Khoa theo Nha Xuat Ban");
            System.out.println("9. Ghi danh sach ra file SACH.TXT");
            System.out.println("10. Doc danh sach tu file SACH.TXT");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1 -> nhapSach(sc, ds, true);
                    case 2 -> nhapSach(sc, ds, false);
                    case 3 -> ds.hienThiTatCa();
                    case 4 -> {
                        System.out.print("Nhap ma sach can tim: ");
                        Sach s = ds.timKiemSach(sc.nextLine().trim());
                        s.hienThiThongTin();
                    }
                    case 5 -> {
                        System.out.print("Nhap ma sach: ");
                        String ma = sc.nextLine().trim();
                        System.out.print("Nhap so luong moi: ");
                        int sl = Integer.parseInt(sc.nextLine().trim());
                        ds.capNhatSoLuong(ma, sl);
                        System.out.println("Cap nhat thanh cong!");
                    }
                    case 6 -> {
                        System.out.print("Nhap ma sach can xoa: ");
                        ds.xoaSach(sc.nextLine().trim());
                        System.out.println("Xoa thanh cong!");
                    }
                    case 7 -> {
                        System.out.printf("Tong tien Sach Giao Khoa: %.0f\n", ds.tinhTongThanhTienSGK());
                        System.out.printf("Tong tien Sach Tham Khao: %.0f\n", ds.tinhTongThanhTienSTK());
                        System.out.printf("Tong tien toan thu vien: %.0f\n", ds.tinhTongTienThuVien());
                        System.out.printf("Trung binh don gia STK: %.0f\n", ds.tinhTrungBinhDonGiaSTK());
                    }
                    case 8 -> {
                        System.out.print("Nhap ten NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine().trim());
                    }
                    case 9 -> {
                        ds.ghiFile(FILE_NAME);
                        System.out.println("Da ghi du lieu vao " + FILE_NAME);
                    }
                    case 10 -> {
                        ds.docFile(FILE_NAME);
                        System.out.println("Da doc du lieu tu " + FILE_NAME);
                        ds.hienThiTatCa();
                    }
                    case 0 -> System.out.println("Da thoat chuong trinh.");
                    default -> System.out.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap dung dinh dang so!");
            } catch (IllegalArgumentException | BookNotFoundException | IOException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }

    private static void nhapSach(Scanner sc, DSSach ds, boolean laSGK) {
        System.out.print("Ma sach: "); String ma = sc.nextLine().trim();
        System.out.print("Tieu de: "); String tieuDe = sc.nextLine().trim();
        System.out.print("Tac gia: "); String tacGia = sc.nextLine().trim();
        System.out.print("Nam xuat ban: "); int namXB = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ngay nhap (dd/MM/yyyy): "); String ngayNhap = sc.nextLine().trim();
        System.out.print("Nha xuat ban: "); String nxb = sc.nextLine().trim();
        System.out.print("Don gia: "); double donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong: "); int soLuong = Integer.parseInt(sc.nextLine().trim());

        if (laSGK) {
            System.out.print("Tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine().trim();
            ds.themSach(ma, tieuDe, tacGia, namXB, ngayNhap, nxb, donGia, soLuong, tinhTrang);
        } else {
            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine().trim());
            ds.themSach(ma, tieuDe, tacGia, namXB, ngayNhap, nxb, donGia, soLuong, thue);
        }
        System.out.println("Them sach thanh cong!");
    }
}
