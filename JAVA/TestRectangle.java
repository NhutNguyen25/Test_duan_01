// package NHUT_JAVA.JAVA;
import java.util.Scanner;
public class TestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // tạo đối tượng r1 bằng constructor không tham số
        System.out.println("Nhap thong tin r1:");
        Rectangle r1 = new Rectangle ();
        // gọi 4 phương thức
        r1.nhap(sc);
        r1.tinhChuVi();       
        r1.tinhDienTich();    
        System.out.println("Thong tin r1");
        r1.hienThiThongTin();

        // tạo đối tượng r2 bằng constructor có 2 tham số (15,5)
        Rectangle r2 = new Rectangle(15, 5);
        // gọi 3 phương thức
        r2.tinhChuVi();       
        r2.tinhDienTich();   
        System.out.println("\nThong tin r2");
        r2.hienThiThongTin();

        System.out.print("Nhap so luong hinh chu nhat: ");
        int n = sc.nextInt();
        Rectangle[] hcn = new Rectangle[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap hinh thu " + (i + 1) + ":");
            // gọi 4 phương thức
            hcn[i] = new Rectangle();
            hcn[i].nhap(sc);
            hcn[i].tinhChuVi();
            hcn[i].tinhDienTich();
        }

        // hiển thị thông tin các HCN
        System.out.println("Thong tin cac HCN");
        for (int i = 0; i < n; i++) {
            System.out.println("Hinh thu " + i + ":");
            hcn[i].hienThiThongTin();
        }

        // hiển thị thông tin hình theo vị trí nhập 
        System.out.print("Nhap vi tri HCN muon xem: ");
        int viTri = sc.nextInt();
        while (viTri < 0 || viTri >= n) {
            System.out.print("Nhap khong hop le nhap lai: ");
            viTri = sc.nextInt();
        }
        System.out.println("Thong tin HCN vi tri " +viTri+ ":");
        hcn[viTri].hienThiThongTin();

        // tổng số lượng hình chữ nhật đã tạo
        System.out.println("\nTong so Hinh Chu Nhat da tao: " +n);
    }
}
