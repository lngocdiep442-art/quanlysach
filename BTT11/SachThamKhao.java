import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
        tinhThanhTien();
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public void tinhThanhTien() {
        this.thanhTien = soLuong * donGia + thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("Nhập thuế: ");
        thue = Double.parseDouble(sc.nextLine());
        tinhThanhTien();
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[SÁCH THAM KHẢO - Thuế: " + thue + "] ");
        super.hienThiThongTin();
    }
}
