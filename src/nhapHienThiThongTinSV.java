//Nhập và hiển thị thông tin của sinh viên gồm: tên, tuổi, điểm trung bình
// 1.Nhập và hiển thị thông tin của 1 sinh viên

// import java.util.Scanner;
// public class nhapHienThiThongTinSV {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Nhap ho ten sinh vien: ");
//         String hoVaTen = sc.nextLine();
//         System.out.print("Nhap tuoi sinh vien: ");
//         int tuoi = sc.nextInt();
//         System.out.print("Nhap diem tb sinh vien: ");
//         float diemTB = sc.nextFloat();
        
//         System.out.println();
//         System.out.println("All STUDENT INFORMATION");
//         System.out.println("Ho ten cua sinh vien: " +hoVaTen);
//         System.out.printf("Tuoi cua sinh vien: %d\n", tuoi);
//         System.out.printf("Diem trung binh cua sinh vien la: %.2f\n", diemTB);
//     }
// }

// 2.Nhập và hiển thị thông tin của 2 sinh viên

// import java.util.Scanner;
// public class nhapHienThiThongTinSV {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         //Nhập thông tin của hai sinh viên
//         System.out.print("Nhap ho ten sinh vien 1: ");
//         String hoVaTen1 = sc.nextLine();
//         System.out.print("Nhap ho ten sinh vien 2: ");
//         String hoVaTen2 = sc.nextLine();
//         System.out.print("Nhap tuoi sinh vien 1: ");
//         int tuoi1 = sc.nextInt();
//         System.out.print("Nhap tuoi sinh vien 2: ");
//         int tuoi2 = sc.nextInt();
//         System.out.print("Nhap diem tb sinh vien 1: ");
//         float diemTB1 = sc.nextFloat();
//         System.out.print("Nhap diem tb sinh vien 2: ");
//         float diemTB2 = sc.nextFloat();
//         //In thông tin của sinh viên thứ nhất
//         System.out.println();
//         System.out.println("FIRST STUDENT INFORMATION");
//         System.out.println("Ho ten cua sinh vien: " +hoVaTen1);
//         System.out.printf("Tuoi cua sinh vien: %d\n", tuoi1);
//         System.out.printf("Diem trung binh cua sinh vien la: %.2f\n", diemTB1);
//         //In thông tin của sinh viên thứ hai
//         System.out.println();
//         System.out.println("SECOND STUDENT INFORMATION");
//         System.out.println("Ho ten cua sinh vien: " +hoVaTen2);
//         System.out.printf("Tuoi cua sinh vien: %d\n", tuoi2);
//         System.out.printf("Diem trung binh cua sinh vien la: %.2f\n", diemTB2);
//     }
// }

// 3.Nhập và hiển thị thông tin của n sinh viên (n được nhập từ bàn phím) 
// (Lưu ý: tìm hiểu và nghiên cứu cách dùng mảng trong Java để làm bài này)

import java.util.Scanner;

public class nhapHienThiThongTinSV {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt();
        // Xóa Enter sau nextInt() tránh mất dòng
        sc.nextLine(); 

        // Tạo 3 mảng để lưu thông tin sinh viên tên, tuổi và điểm
        String[] hoTen = new String[n];
        int[] tuoi = new int[n];
        float[] diemTB = new float[n];

        // Nhập thông tin cho từng sinh viên
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thông tin sinh vien");

            System.out.print("Ho va ten: ");
            hoTen[i] = sc.nextLine();

            System.out.print("Tuoi: ");
            tuoi[i] = sc.nextInt();

            System.out.print("Diem trung binh: ");
            diemTB[i] = sc.nextFloat();
            // Xóa Enter sau nextInt() tránh mất dòng
            sc.nextLine(); 
        }

        // Hiển thị thông tin sinh viên đã nhập
        System.out.println("\nTHONG TIN CAC SINH VIEN");
        for (int i = 0; i < n; i++) {
            System.out.println("Ho va ten: " + hoTen[i]);
            System.out.println("Tuoi: " + tuoi[i]);
            System.out.printf("Diem trung binh: %.2f\n", diemTB[i]);
        }
    }
}
