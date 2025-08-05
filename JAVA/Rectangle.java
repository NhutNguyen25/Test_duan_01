// 4 thuộc tính chiều dài, chiều rộng, chu vi, và diện tích với kiểu dữ liệu float với phạm vi truy cập là private
// 1 thuộc tính kiểu int đặt tên là count dùng để đếm số lượng hình chữ nhật đã tạo, cứ mỗi lần tạo mới một đối tượng, biến này sẽ tăng lên 1
// 2 constructors: 1 không có tham số, 1 có tham 2 tham số với phạm vi truy cập là public
// Các phương thức setters và getters cho các thuộc tính với phạm vi truy cập là public
// 3 phương thức: void nhap(), float tinhChuVi(), float tinhDienTich(), void hienThiThongTin() với phạm vi truy cập là public
// package NHUT_JAVA.JAVA;

import java.util.Scanner;

public class Rectangle {
    // khai báo 4 thuộc tính phạm vi private
    private float length;
    private float width;
    private float chuVi;
    private float dienTich;
    public static int count = 0;

    // constructor không có tham số
    public Rectangle() {
        count++;
    }
    // constructor có 2 tham số
    public Rectangle(float length, float width) {
        this.length = length;
        this.width = width;
        this.chuVi = tinhChuVi();
        this.dienTich = tinhDienTich();
        count++;
    }   

    // setters
        public void setLength(float length) { 
            this.length = length; 
        }
        public void setWidth(float width) { 
            this.width = width; 
        }
        public void setChuVi(float chuVi) { 
            this.chuVi = chuVi; 
        }
        public void setDienTich(float dienTich) { 
            this.dienTich = dienTich; 
        }
    // getters
        public float getLength() { return length; }
        public float getWidth() { return width; }
        public float getChuVi() { return chuVi; }
        public float getDienTich() { return dienTich; }  

    // nhập dữ liệu
    public void nhap(Scanner in) {
        System.out.print("Nhap chieu rong: ");
        width = in.nextFloat();
        while (width <= 0) {
            System.out.print("Nhap chieu rong phai > 0: ");
            width = in.nextFloat();
        }

        System.out.print("Nhap chieu dai: ");
        length = in.nextFloat();
        while (length <= 0) {
            System.out.print("Nhap chieu dai phai > 0: ");
            length = in.nextFloat();
        }
        // lưu Cv và DT sau khi nhập xong
        chuVi = tinhChuVi();
        dienTich = tinhDienTich();
    }

    // tính chu vi
    public float tinhChuVi() {
        return (length + width) * 2;
    }
    // tính diện tích
    public float tinhDienTich() {
        return (length * width);
    }

    // hiển thị thông tin
    public void hienThiThongTin() {
        System.out.printf("Chieu dai = %.2f, Chieu rong = %.2f\n", length, width);
        System.out.printf("Dien tich = %.2f, Chu vi = %.2f\n", dienTich, chuVi);
    }
}
