import java.io.*;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // Nap chong (Overloading) 1: Them doi tuong Sach da tao san
    public void themSach(Sach sach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new IllegalArgumentException("Ma sach da ton tai: " + sach.getMaSach());
            }
        }
        danhSach.add(sach);
    }

    // Nap chong (Overloading) 2: Tao va them SachGiaoKhoa
    public void themSach(String maSach, String tieuDe, String tacGia, int namXB,
                         String ngayNhap, String nxb, double donGia, int soLuong, String tinhTrang) {
        themSach(new SachGiaoKhoa(maSach, tieuDe, tacGia, namXB, ngayNhap, nxb, donGia, soLuong, tinhTrang));
    }

    // Nap chong (Overloading) 3: Tao va them SachThamKhao
    public void themSach(String maSach, String tieuDe, String tacGia, int namXB,
                         String ngayNhap, String nxb, double donGia, int soLuong, double thue) {
        themSach(new SachThamKhao(maSach, tieuDe, tacGia, namXB, ngayNhap, nxb, donGia, soLuong, thue));
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (Sach s : danhSach) {
            s.hienThiThongTin();
        }
    }

    public Sach timKiemSach(String maSach) throws BookNotFoundException {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
    }

    public void xoaSach(String maSach) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        danhSach.remove(s);
    }

    public void capNhatSoLuong(String maSach, int soLuongMoi) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        s.setSoLuong(soLuongMoi);
    }

    public double tinhTongThanhTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tinhTongThanhTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tinhTongTienThuVien() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tong / dem;
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean found = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.hienThiThongTin();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co sach giao khoa nao cua NXB: " + nxb);
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new FileNotFoundException("Chua co file: " + tenFile);
        }
        danhSach.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(";", -1);
                if (p.length != 10) {
                    throw new IOException("Dong du lieu khong hop le: " + line);
                }
                String loai = p[0];
                if (loai.equals("SGK")) {
                    themSach(p[1], p[2], p[3], Integer.parseInt(p[4]), p[5], p[6],
                             Double.parseDouble(p[7]), Integer.parseInt(p[8]), p[9]);
                } else if (loai.equals("STK")) {
                    themSach(p[1], p[2], p[3], Integer.parseInt(p[4]), p[5], p[6],
                             Double.parseDouble(p[7]), Integer.parseInt(p[8]), Double.parseDouble(p[9]));
                } else {
                    throw new IOException("Loai sach khong hop le: " + loai);
                }
            }
        }
    }
}
