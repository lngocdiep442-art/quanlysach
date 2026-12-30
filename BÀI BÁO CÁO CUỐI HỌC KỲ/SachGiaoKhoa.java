public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        String ngayNhap, String nhaXuatBan, double donGia, int soLuong,
                        String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, nhaXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu")) {
            throw new IllegalArgumentException("Tinh trang chi nhan 'moi' hoac 'cu'");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        double thanhTien = getSoLuong() * getDonGia();
        return tinhTrang.equalsIgnoreCase("cu") ? thanhTien * 0.5 : thanhTien;
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf(" Tinh trang: %-4s |\n", tinhTrang);
    }

    @Override
    public String toFileString() {
        return String.join(";", getLoaiSach(), getMaSach(), getTieuDe(), getTacGia(),
                String.valueOf(getNamXuatBan()), getNgayNhap(), getNhaXuatBan(),
                String.valueOf(getDonGia()), String.valueOf(getSoLuong()), tinhTrang);
    }
}
