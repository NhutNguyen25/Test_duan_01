package NHUT_JAVA.JAVA;
import java.util.Scanner;
public class Main4class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("Chon hinh ma ban muon tao");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("0. Thoat chuong trinh");
        System.out.println("Nhap 1 hoac 2 de chay chuong trinh");
        choice = sc.nextInt();
        sc.nextLine(); 

        if (choice == 0) {
            return; 
        }
        // sử dụng swithc để ss nhiều gtr với nhau 
        switch (choice) {
            case 1:
                // Nhập thông tin hình tròn
                System.out.print("Nhap ban kinh: ");
                double radius = sc.nextDouble();
                sc.nextLine();
                System.out.print("Nhap mau sac: ");
                String color1 = sc.nextLine();
                System.out.print("To mau hay khong chon (true/false): ");
                boolean filled1 = sc.nextBoolean();

                Cricle4class circle = new Cricle4class(radius, color1, filled1);
                System.out.println("Thong tin cua hinh tron la");
                System.out.println(circle.toString());
                System.out.printf("Dien tich:%.2f\n" ,circle.getArea());
                System.out.printf("Chu vi:%.2f\n " ,circle.getPerimeter());
                break;

            case 2:
                System.out.print("Nhap chieu rong: ");
                double width = sc.nextDouble();
                System.out.print("Nhap chieu cao: ");
                double height = sc.nextDouble();
                sc.nextLine();
                System.out.print("Nhap mau sac: ");
                String color2 = sc.nextLine();
                System.out.print("To mau hay khong chon (true/false): ");
                boolean filled2 = sc.nextBoolean();

                Rectangle4class rectangle = new Rectangle4class(width, height, color2, filled2);
                System.out.println("Thong tin cua hinh chu nhat la");
                System.out.println(rectangle.toString());
                System.out.printf("Dien tich:%.2f\n" ,rectangle.getArea());
                System.out.printf("Chu vi:%.2f\n " ,rectangle.getPerimeter());
                break;

        }
    }
}
