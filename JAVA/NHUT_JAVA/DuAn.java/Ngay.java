public class Ngay {
    private int ngayDat;
    private int thangDat;
    private int namDat;
    private int ngayNhan;
    private int thangNhan;
    private int namNhan;

    // Constructor mặc định: chỉ nhận ngày đặt và tính ngày nhận mặc định
    public Ngay(int ngayDat, int thangDat, int namDat) {
        this.ngayDat = ngayDat;
        this.thangDat = thangDat;
        this.namDat = namDat;

        if (ngayDat + 3 > 31) {
            this.ngayNhan = (ngayDat + 3) - 31;
            this.thangNhan = thangDat + 1;

            if (this.thangNhan > 12) {
                this.thangNhan = 1;
                this.namNhan = namDat + 1;
            }
        } else {
            this.ngayNhan = ngayDat + 3;
            this.thangNhan = thangDat;
            this.namNhan = namDat;
        }
    }

    public void setNgayDat(int ngayDat) {
        this.ngayDat = ngayDat;
    }
    public int getNgayDat() {
        return ngayDat;
    }
    public void setThangDat(int thangDat) {
        this.thangDat = thangDat;
    }
    public int getThangDat() {
        return thangDat;
    }
    public void setNamDat(int namDat) {
        this.namDat = namDat;
    }
    public int getNamDat() {
        return namDat;
    }

    public void setNgayNhan(int ngayNhan) {
        this.ngayNhan = ngayNhan;
    }
    public int getNgayNhan() {
        return ngayNhan;
    }
    public void setThangNhan(int thangNhan) {
        this.thangNhan = thangNhan;
    }
    public int getThangNhan() {
        return thangNhan;
    }
    public void setNamNhan(int namNhan) {
        this.namNhan = namNhan;
    }
    public int getNamNhan() {
        return namNhan;
    }

    public Ngay(int ngayDat, int thangDat, int namDat, int ngayNhan, int thangNhan, int namNhan) {
        this.ngayDat = ngayDat;
        this.thangDat = thangDat;
        this.namDat = namDat;
        this.ngayNhan = ngayNhan;
        this.thangNhan = thangNhan;
        this.namNhan = namNhan;
    }

    @Override
    public String toString() {
        return "Ngay dat hang : " + ngayDat + "/" + thangDat + "/" + namDat +
               "\nNgay nhan hang: " + ngayNhan + "/" + thangNhan + "/" + namNhan;
    }
}
