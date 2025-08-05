public abstract class NhanVien {
    protected String ten;
    protected String maNV;

    public NhanVien(String maNV, String ten) {
        this.maNV = maNV;
        this.ten = ten;
    }

    public String layMaTenNV() {
        return maNV + " - " + ten;
    }
    
    public void hienThiThongTin() {
        System.out.println("Nhan vien: " + ten + ", Ma NV: " + maNV);
    }
}
