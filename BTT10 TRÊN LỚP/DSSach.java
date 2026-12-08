import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> listSach;

    public DSSach() {
        listSach = new ArrayList<>();
    }

    public void themSach(Sach s) {
        listSach.add(s);
        System.out.println("✅ Thêm sách thành công!");
    }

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
