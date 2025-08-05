
class Laptop extends SanPham {
    private String hang;

    public Laptop(String maSP, String tenSP, double gia, String hang) {
        super(maSP, tenSP, gia);
        this.hang = hang;
    }

    public String getHang() {
        return hang;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Hang laptop: " + hang);
    }
}
