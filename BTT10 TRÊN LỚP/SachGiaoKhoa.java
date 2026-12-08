import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoi; // true: Mới, false: Cũ

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            boolean tinhTrangMoi) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrangMoi = tinhTrangMoi;
        tinhThanhTien();
    }

    public boolean isTinhTrangMoi() {
        return tinhTrangMoi;
    }

    public void setTinhTrangMoi(boolean tinhTrangMoi) {
        this.tinhTrangMoi = tinhTrangMoi;
    }

    @Override
    public void tinhThanhTien() {
        if (tinhTrangMoi) {
            this.thanhTien = soLuong * donGia;
        } else {
            this.thanhTien = soLuong * donGia * 0.5;
        }
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("Nhập tình trạng (1: Mới, 0: Cũ): ");
        int tt = Integer.parseInt(sc.nextLine());
        tinhTrangMoi = (tt == 1);
        tinhThanhTien();
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[SÁCH GIÁO KHOA] ");
        super.hienThiThongTin();
    }
}
