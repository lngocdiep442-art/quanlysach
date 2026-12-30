public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        String ngayNhap, String nhaXuatBan, double donGia, int soLuong,
                        double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, nhaXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String getLoaiSach() {
        return "STK";
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf(" Thue: %10.0f |\n", thue);
    }

    @Override
    public String toFileString() {
        return String.join(";", getLoaiSach(), getMaSach(), getTieuDe(), getTacGia(),
                String.valueOf(getNamXuatBan()), getNgayNhap(), getNhaXuatBan(),
                String.valueOf(getDonGia()), String.valueOf(getSoLuong()), String.valueOf(thue));
    }
}
