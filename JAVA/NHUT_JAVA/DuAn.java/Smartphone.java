
class Smartphone extends SanPham {
    private String heDieuHanh;

    public Smartphone(String maSP, String tenSP, double gia, String heDieuHanh) {
        super(maSP, tenSP, gia);
        this.heDieuHanh = heDieuHanh;
    }

    public String getHeDieuHanh() {
        return heDieuHanh;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("He dieu hanh: " + heDieuHanh);
    }
}

