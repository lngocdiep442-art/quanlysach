import java.time.Year;

public abstract class Sach implements IThanhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private String ngayNhap; // Định dạng dd/MM/yyyy
    private String nhaXuatBan;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                String ngayNhap, String nhaXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        this.ngayNhap = ngayNhap;
        this.nhaXuatBan = nhaXuatBan;
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        int currentYear = Year.now().getValue();
        if (namXuatBan < 1500 || namXuatBan > currentYear) {
            throw new IllegalArgumentException(
                "Nam xuat ban phai nam trong khoang 1500 - " + currentYear);
        }
        this.namXuatBan = namXuatBan;
    }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am");
        }
        this.soLuong = soLuong;
    }

    public abstract String getLoaiSach();
    public abstract String toFileString();

    public void hienThiThongTin() {
        System.out.printf("| %-8s | %-20s | %-15s | %-5d | %-10s | %-15s | %10.0f | %4d | %12.0f |",
                maSach, tieuDe, tacGia, namXuatBan, ngayNhap, nhaXuatBan, donGia, soLuong, tinhThanhTien());
    }
}
