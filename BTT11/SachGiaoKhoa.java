import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoiCu; // true: Mới, false: Cũ

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, boolean tinhTrangMoiCu) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
        tinhThanhTien();
    }

    public boolean isTinhTrangMoiCu() { return tinhTrangMoiCu; }
    public void setTinhTrangMoiCu(boolean tinhTrangMoiCu) { this.tinhTrangMoiCu = tinhTrangMoiCu; }

    @Override
    public void tinhThanhTien() {
        if (tinhTrangMoiCu) {
            this.thanhTien = soLuong * donGia;
        } else {
            this.thanhTien = soLuong * donGia * 0.5;
        }
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("Nhập tình trạng (1: Mới, 0: Cũ): ");
        tinhTrangMoiCu = Integer.parseInt(sc.nextLine()) == 1;
        tinhThanhTien();
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[SÁCH GIÁO KHOA - " + (tinhTrangMoiCu ? "Mới" : "Cũ") + "] ");
        super.hienThiThongTin();
    }
}
