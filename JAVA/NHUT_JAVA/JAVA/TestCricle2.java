package NHUT_JAVA.JAVA;
import java.util.Scanner;
public class TestCricle2 {
public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    // Nhập số lượng hình tròn
    System.out.print("Nhap so luong hinh tron: ");
    int n = sc.nextInt();
    Cricle2[] DanhSachHinhTron = new Cricle2[n];

    // Nhập thông tin cho các hình tròn
    for (int i = 0; i < n; i++) {
        System.out.println("Nhap thong tin hinh tron thu " + (i + 1));
        System.out.print("Ban kinh: ");
        float r = sc.nextFloat();
        sc.nextLine();  
        System.out.print("Mau sac: ");
        String color = sc.nextLine();
        System.out.println();
        DanhSachHinhTron[i] = new Cricle2(r, color);
    }
    //Hiển thị thông tin các hình tròn
    System.out.println("Danh sach hinh tron:");
    System.out.println(getListCircleInfo(DanhSachHinhTron));

    //Số hình tròn đã tạo
    System.out.println("So luong Hinh Tron da tao: " + Cricle2.getCount());
    }
    // in thông tin danh sách hình tròn
    public static String getListCircleInfo(Cricle2[] list) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        for (int i = 0; i < list.length; i++) {
            if (list[i] != null) {
                sb.append("Circle: ").append(list[i].toString());
                if (i < list.length - 1) {
                    sb.append(",\n ");
                }
            }
        }

        sb.append("}");
        return sb.toString();
    }
}

