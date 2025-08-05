package OOP;
import java.util.Scanner;

public class HinhChuNhat {
    // khai báo các thuộc tính
    float width;
    float length;
    // nhập dữ liệu cho hình chữ nhật
    void nhap (){
        Scanner in = new Scanner(System.in);
        System.out.println("Nhap chieu rong: ");
        width = in.nextFloat();
        System.out.println();
        System.out.println("Nhap chieu dai: ");
        length = in.nextFloat();
    }
    // tính chu vi và diện tích
        float tinhChuVi(){
            return (width + length) * 2;
        }
        float tinhDienTich(){
            return (width * length);
        }
    // hiển thị CV và DT
    void display(){
        System.out.printf("Chu vi cua hinh chu nhat co chieu rong %.2f chieu dai %.2f co Chu vi %.2f va Dien tich %.2f la: %.2f",width,length,tinhChuVi(),tinhDienTich());
    }
}
public static void main (String [] args) {
    // tạo 1 đối tượng
    Rectangle r1 = new Rectangle();
    r1.nhap();
    r1.display();
}