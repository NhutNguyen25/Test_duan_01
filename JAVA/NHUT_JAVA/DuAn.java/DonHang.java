import java.time.LocalDate;

class DonHang {
    private SanPham sanPham;
    private NhanVienGiaoHang nhanVien;

    private LocalDate ngayDatHang = LocalDate.now();
    private LocalDate ngayGiaoHang = ngayDatHang.plusDays(3);
    private static int count = 0;

    public DonHang(SanPham sp, NhanVienGiaoHang nv) {
        this.sanPham = sp;
        this.nhanVien = nv;
        count++; 
    }
    
    public void setNhanVien(NhanVienGiaoHang nv) {
        this.nhanVien = nv;
    }
    public NhanVienGiaoHang getNhanVien() {
        return nhanVien;
    }
    // hiển thị sl
    public static int getSoLuongDonHang() {
        return count;
    }

    public LocalDate getNgayDatHang() {
        return ngayDatHang;
    }
    public LocalDate getNgayGiaoHang() {
        return ngayGiaoHang;
    }

    // hiển thị thông tin
    public void hienThiDonHang() {
        sanPham.hienThiThongTin();
        nhanVien.hienThiThongTin();
        System.out.println(ngayDatHang);
        System.out.println(ngayGiaoHang);
    }
}
