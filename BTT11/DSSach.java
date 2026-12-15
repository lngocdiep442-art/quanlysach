import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> listSach;

    public DSSach() {
        listSach = new ArrayList<>();
    }

    // --- YÊU CẦU 2: NẠP CHỒNG PHƯƠNG THỨC themSach() ---

    // Phiên bản 1: Thêm một đối tượng Sach đã được tạo sẵn
    public void themSach(Sach s) {
        if (s != null) {
            s.tinhThanhTien();
            listSach.add(s);
            System.out.println("✅ Đã thêm sách mã '" + s.getMaSach() + "' vào thư viện!");
        }
    }

    // Phiên bản 2: Tạo và thêm SachThamKhao từ thông tin cơ bản và thue
    public void themSach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        listSach.add(stk);
        System.out.println("✅ Đã tạo và thêm Sách Tham Khảo mã '" + maSach + "'!");
    }

    // Phiên bản 3: Tạo và thêm SachGiaoKhoa từ thông tin cơ bản và tinhTrangMoiCu
    public void themSach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            boolean tinhTrangMoiCu) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
        listSach.add(sgk);
        System.out.println("✅ Đã tạo và thêm Sách Giáo Khoa mã '" + maSach + "'!");
    }

    // --- YÊU CẦU 3: TÍNH TỔNG TIỀN TẤT CẢ SÁCH TRONG THƯ VIỆN ---
    public double tinhTongThanhTien() {
        double tongTien = 0;
        for (Sach s : listSach) {
            s.tinhThanhTien(); // Gọi đa hình
            tongTien += s.getThanhTien();
        }
        return tongTien;
    }

    // Các chức năng quản lý kế thừa từ Tuần 10
    public boolean xoaSach(String maSach) {
        for (int i = 0; i < listSach.size(); i++) {
            if (listSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                listSach.remove(i);
                System.out.println("✅ Đã xóa sách mã: " + maSach);
                return true;
            }
        }
        System.out.println("❌ Không tìm thấy sách mã: " + maSach);
        return false;
    }

    public boolean capNhatSach(String maSach, Scanner sc) {
        for (Sach s : listSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                System.out.println("--- NHẬP THÔNG TIN MỚI CHO SÁCH " + maSach + " ---");
                s.nhapThongTin(sc);
                System.out.println("✅ Cập nhật thành công!");
                return true;
            }
        }
        System.out.println("❌ Không tìm thấy sách mã: " + maSach);
        return false;
    }

    public void thongKeTheoLoai() {
        int soLuongSGK = 0, soLuongSTK = 0;
        double tongTienSGK = 0, tongTienSTK = 0;

        for (Sach s : listSach) {
            s.tinhThanhTien();
            if (s instanceof SachGiaoKhoa) {
                soLuongSGK++;
                tongTienSGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                soLuongSTK++;
                tongTienSTK += s.getThanhTien();
            }
        }

        System.out.println("\n================ THỐNG KÊ THEO LOẠI SÁCH ================");
        System.out.println("Sách Giáo Khoa : " + soLuongSGK + " đầu sách | Tổng tiền: " + tongTienSGK + " VNĐ");
        System.out.println("Sách Tham Khảo : " + soLuongSTK + " đầu sách | Tổng tiền: " + tongTienSTK + " VNĐ");
        System.out.println("Tổng cộng      : " + listSach.size() + " đầu sách");
    }

    public void hienThiDanhSach() {
        if (listSach.isEmpty()) {
            System.out.println("⚠️ Danh sách sách hiện đang trống!");
            return;
        }
        System.out.println("\n================ DANH SÁCH SÁCH THƯ VIỆN ================");
        for (Sach s : listSach) {
            s.hienThiThongTin();
        }
    }
}
