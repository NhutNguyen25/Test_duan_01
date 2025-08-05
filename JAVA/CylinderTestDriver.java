// 2. Triển khai lớp Cylinder bằng Java, và viết lớp CylinderTestDriver để tạo đối tượng và 
// kiểm tra lớp Cylinder chạy thế nào. Tạo từng đối tượng, tạo mảng các đối tượng để test.
// Làm 2 cách, nhập trực tiếp trên code, và nhập từ bàn phím.

import java.util.Scanner;

public class CylinderTestDriver {
    public static void main(String[] args) {
        // cách 1 tạo các đối tượng 
        System.out.println("Cac doi tuong da tao");
        System.out.println();
        // đối tượng đã cho sẵn ở lớp Cylinder
        Cylinder c1 = new Cylinder();
        Cylinder c2 = new Cylinder(10, 3.5f, "blue");
        // gọi phương thức ép kiểu dl
        System.out.println("Cylinder 1: " +c1.toString());
        System.out.println("Cylinder 2: " +c2.toString());
        // gọi phương thức tinnh dt
        System.out.printf("Dien tich toan phan Cylinder 1: %.2f\n" ,c1.getArea());
        System.out.printf("Dien tich toan phan Cylinder 2: %.2f\n" ,c2.getArea());
        // System.out.println();

        // cách 2 tạo mảng các đối tượng
        Scanner sc = new Scanner(System.in);
        // System.out.println("Cac doi tuong duoc nhap tu ban phim");
        System.out.println();
        System.out.print("Nhap so luong hinh tru: ");
        int n = sc.nextInt();
        sc.nextLine();
        Cylinder[] cylinders = new Cylinder[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin hinh tru thu " +(i + 1)+ ":");
            System.out.print("Ban kinh: ");
            float radius = sc.nextFloat();
            System.out.print("Chieu cao: ");
            int height = sc.nextInt();
            sc.nextLine();
            System.out.print("Mau sac: ");
            String color = sc.nextLine();

            // tạo đt gọi constructor sau đó lưu vào biến i
            // gọi 3 phương thức
            Cylinder c = new Cylinder();  
            c.setRadius(radius);
            c.setHeight(height);
            c.setColor(color);
            cylinders[i] = c;
        }
        System.out.println();
        System.out.println("Thong tin cac hinh tru da nhap");
        System.out.println();
        for (int i = 0; i < cylinders.length; i++) {
            System.out.println("Cylinder " +(i + 1)+ ": " +cylinders[i].toString());
            System.out.printf("Dien tich toan phan: %.2f\n" ,cylinders[i].getArea());
        }
    }
}
