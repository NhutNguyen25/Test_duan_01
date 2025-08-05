package NHUT_JAVA.JAVA;
import java.util.Scanner;
public class TextBook {
    public static void main(String[] args) {
        // đối tượng bằng constructor có tham số
        Book book1 = new Book(101, "Tat den", "Van hoc", "To Huu", "10/06", 2025, 200000);

        // đối tượng bằng constructor mặc định
        Scanner sc = new Scanner(System.in);
        Book book2 = new Book();
        System.out.println("Nhap thong tin cho sach thu 2 ");

        System.out.println("Nhap ma sach  > 000 and < 999: ");
        int id = sc.nextInt();
        sc.nextLine(); 
        System.out.println("Nhap ten sach: ");
        String tensach = sc.nextLine();
        System.out.println("Nhap the loai: ");
        String theloai = sc.nextLine();
        System.out.println("Nhap tac gia: ");
        String tacgia = sc.nextLine();
        System.out.println("Nhap ngay xuat ban: ");
        String ngayxuatban = sc.nextLine();
        System.out.println("Nhap nam xuat ban: ");
        int namxuatban = sc.nextInt();
        System.out.println("Nhap gia sach: ");
        double gia = sc.nextDouble();

        // gán dữ liệu vào book2 khi ta sd constructor mặc định new Book()
        book2.setIdBook(id);
        book2.setTensach(tensach);
        book2.setTheloai(theloai);
        book2.setTacgia(tacgia);
        book2.setNgayxuatban(ngayxuatban);
        book2.setNamxuatban(namxuatban);
        book2.setGia(gia);

        // in thông tin sách 
        System.out.println();
        System.out.println("Hien thi thông tin sach 1");
        System.out.println(book1);
        System.out.println();
        System.out.println("Hien thi thông tin sach 2");
        System.out.println(book2);

        // số sách đã tạo
        System.out.println();
        System.out.println("Tong so sach da tao: " +Book.getCount());

    }
}
