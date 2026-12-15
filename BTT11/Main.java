import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon = 0;

        do {
            System.out.println("\n========== QUẢN LÝ THƯ VIỆN (TUẦN 11 - ĐA HÌNH) ==========");
            System.out.println("1. Thêm Sách Giáo Khoa (truyền thông tin cơ bản + tình trạng)");
            System.out.println("2. Thêm Sách Tham Khảo (truyền thông tin cơ bản + thuế)");
            System.out.println("3. Thêm đối tượng Sách đã tạo sẵn");
            System.out.println("4. Hiển thị danh sách sách");
            System.out.println("5. Cập nhật thông tin sách theo mã");
            System.out.println("6. Xóa sách theo mã");
            System.out.println("7. Thống kê theo loại sách");
            System.out.println("8. Tính tổng tiền tất cả sách trong thư viện");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng (0-8): ");

            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1:
                    System.out.println("\n--- NHẬP SÁCH GIÁO KHOA ---");
                    System.out.print("Nhập mã sách: ");
                    String maSGK = sc.nextLine();
                    System.out.print("Nhập ngày nhập (dd/mm/yyyy): ");
                    String ngaySGK = sc.nextLine();
                    System.out.print("Nhập đơn giá: ");
                    double giaSGK = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhập số lượng: ");
                    int slSGK = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập NXB: ");
                    String nxbSGK = sc.nextLine();
                    System.out.print("Tình trạng (1: Mới, 0: Cũ): ");
                    boolean moiCu = Integer.parseInt(sc.nextLine()) == 1;

                    ds.themSach(maSGK, ngaySGK, giaSGK, slSGK, nxbSGK, moiCu);
                    break;

                case 2:
                    System.out.println("\n--- NHẬP SÁCH THAM KHẢO ---");
                    System.out.print("Nhập mã sách: ");
                    String maSTK = sc.nextLine();
                    System.out.print("Nhập ngày nhập (dd/mm/yyyy): ");
                    String ngaySTK = sc.nextLine();
                    System.out.print("Nhập đơn giá: ");
                    double giaSTK = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhập số lượng: ");
                    int slSTK = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập NXB: ");
                    String nxbSTK = sc.nextLine();
                    System.out.print("Nhập thuế: ");
                    double thue = Double.parseDouble(sc.nextLine());

                    ds.themSach(maSTK, ngaySTK, giaSTK, slSTK, nxbSTK, thue);
                    break;

                case 3:
                    System.out.print("Chọn loại sách muốn tạo (1: SGK, 2: STK): ");
                    int loai = Integer.parseInt(sc.nextLine());
                    Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
                    s.nhapThongTin(sc);
                    ds.themSach(s);
                    break;

                case 4:
                    ds.hienThiDanhSach();
                    break;

                case 5:
                    System.out.print("Nhập mã sách cần cập nhật: ");
                    ds.capNhatSach(sc.nextLine(), sc);
                    break;

                case 6:
                    System.out.print("Nhập mã sách cần xóa: ");
                    ds.xoaSach(sc.nextLine());
                    break;

                case 7:
                    ds.thongKeTheoLoai();
                    break;

                case 8:
                    System.out
                            .println("Tổng thành tiền tất cả sách trong thư viện: " + ds.tinhTongThanhTien() + " VNĐ");
                    break;

                case 0:
                    System.out.println("Đã thoát chương trình.");
                    break;

                default:
                    System.out.println("❌ Lựa chọn không hợp lệ!");
                    break;
            }
        } while (chon != 0);

        sc.close();
    }
}
