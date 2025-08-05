// Giả định các em muốn xây dựng ứng dụng quản lý thư viện áp dụng kỹ thuật lập trình hướng đối tượng. 
// Trong ứng dụng này, các em bắt đầu nghĩ về các đối tượng, các thuộc tính cũng như các phương thức của các đối tượng.
// Vì đây là ứng dụng quản lý thư viện, nên chắc chắn đầu tiên các em nghĩ về 
// các quyển sách như một đối tượng tham gia vào hệ thống này, vì vậy các em tạo lớp Book đầu tiên.
// Các em được yêu cầu:
// 1. Phân tích và thiết kế lớp Book
// 2. Triển khai lớp Book bằng Java

package NHUT_JAVA.JAVA;
public class Book {
    // tạo các thuộc tính 
    private int    idBook;
    private String tensach;
    private String theloai;
    private String tacgia;
    private String ngayxuatban;
    private int    namxuatban;
    private double gia;
    private static int count = 0;

    // constructor
    public Book (){
        count++;
    }
    public Book (int idBook, String tensach, String theloai, String tacgia, String ngayxuatban, int namxuatban, double gia) {
        this.idBook = idBook;
        this.tensach = tensach;
        this.theloai = theloai;
        this.tacgia = tacgia;
        this.ngayxuatban = ngayxuatban;
        this.namxuatban = namxuatban;
        this.gia = gia;
        count++;
    }

    // get, set
    public int getIdBook() {
        return idBook;
    }
    public void setIdBook(int idBook) {
    int defaultValue = 000; 
    if (idBook < 000 || idBook > 999) {
        this.idBook = defaultValue;
    } 
    else {
        this.idBook = idBook;
    }
}
    public String getTensach() {
        return tensach;
    }
    public void setTensach(String tensach) {
        this.tensach = tensach;
    }
    public String getTheloai() {
        return theloai;
    }

    public void setTheloai(String theloai) {
        this.theloai = theloai;
    }

    public String getTacgia() {
        return tacgia;
    }

    public void setTacgia(String tacgia) {
        this.tacgia = tacgia;
    }

    public String getNgayxuatban() {
        return this.ngayxuatban;
    }

    public void setNgayxuatban(String ngayxuatban) {
//     if (ngayxuatban == null) {
//         System.out.println("Ban da Nhap null ngay mac dinh se tra ve la: ");
//         this.ngayxuatban = "11/06";
//     } 
//     else {
        this.ngayxuatban = ngayxuatban;
    }
// }

    public int getNamxuatban() {
        return namxuatban;
    }
    public void setNamxuatban(int namxuatban) {
    if( (namxuatban < 0000) || (namxuatban > 2025)) {
        this.namxuatban = 2025;
    } 
    else {
        this.namxuatban = namxuatban;
    }
}
    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
    if (gia < 0) {
        this.gia = 20000;
    } 
    else {
        this.gia = gia;
    }
}    
    public static int getCount() {
        return count;
    }

    // hiển thị thông tin sách
    @Override
    public String toString() {
        return "ID sach: " + idBook + "\n" + "Ten sach:" + tensach + "\n" + "The loai: " + theloai + "\n" + "Tac gia: " + tacgia + "\n" + "Ngay xuat ban: " + ngayxuatban + "\n" + "Nam xuat ban: " + namxuatban + "\n" + "Gia: " + gia;
    }
}

