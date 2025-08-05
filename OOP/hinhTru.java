
// 3. Trong hàm void main, tạo 2 đối tượng hình chữ nhật với chiều dài và chiều rộng lần lượt là (10,5) và (15,8) 
// sau đó gọi hienThiThongTin() để hiển thị thông tin của hai hình chữ nhật này.
// 4. Tạo mảng gồm n hình chữ nhật (n nhập từ bàn phím), nhập thông tin cho n hình chữ nhật này 
// và hiển thị thông tin của các hình lên màn hình
package NHUT_JAVA.JAVA;
import java.util.Scanner;

public class HinhChuNhat {
    // khai báo các thuộc tính
    float width;
    float length;
    // tạo đối tượng có giá trị cụ thể (Constructor có tham số)
    public HinhChuNhat(float length, float width) {
        this.length = length;
        this.width = width;
    }
    // tạo đối tượng rỗng để nhập dữ liệu (Constructor không tham số)
    public HinhChuNhat() {
    }

    // nhập dữ liệu cho hình chữ nhật
    void nhap(Scanner in) {
        System.out.print("Nhap chieu rong: ");
        width = in.nextFloat();
        while (width < 0) {
            System.out.print("Nhap chieu rong phai > 0: ");
            width = in.nextFloat();
        }
        System.out.print("Nhap chieu dai: ");
        length = in.nextFloat();
        while (length < 0) {
            System.out.print("Nhap chieu dai phai > 0: ");
            length = in.nextFloat();
        }
    }

    // tính chu vi và diện tích
    float tinhChuVi() {
        return (width + length) * 2;
    }
    float tinhDienTich() {
        return (width * length);
    }

    // hiển thị CV và DT
    // void display() {
    //     System.out.printf("Chu vi va dien tich cua hinh chu nhat co chieu rong = %.2f va chieu dai = %.2f la ", width, length);
    //     System.out.println();
    //     System.out.println("Chu vi cua hinh chu nhat la: " + tinhChuVi());
    //     System.out.println("Dien tich cua hinh chu nhat la: " + tinhDienTich());
    // }
    // thêm phương thức hiển thị thông tin
    void hienThiThongTin() {
        System.out.printf("Chieu dai = %.2f, Chieu rong = %.2f\n" ,length,width);
        System.out.printf("Dien tich = %.2f, Chu vi = %.2f\n" ,tinhDienTich(),tinhChuVi());
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        String result = "Chieu dai = " + length + " chieu rong = " + width +
        "\nDien tich = " + tinhDienTich() + " chu vi = " + tinhChuVi();

        return result;
    }

 class hoTro {
    //những biến lưu màu chữ
    public static final String TEXT_RED = "\u001B[31m";
    public static final String TEXT_BLACK = "\u001B[30m";
    public static final String TEXT_GREEN = "\u001B[32m";
    public static final String TEXT_BLUE = "\u001B[34m";
    public static final String TEXT_RESET = "\u001B[0m";
    public static final String TEXT_PURPLE = "\u001B[35m";
    public static final String TEXT_CYAN = "\u001B[36m";
    public static final String TEXT_YELLOW = "\u001B[33m";
    public static final String TEXT_WHITE = "\u001B[37m";
    public static final Scanner SC = new Scanner(System.in);


    //hiên thị ra màn hình dòng message với màu mình truyền vào
    public static void Write(String message, String color) 
    {
        //cú pháp để hiện thị ra chữ với màu
        System.out.print(color + message);
        //reset lại màu về text_reset
        System.out.print(TEXT_RESET);
    
    }

    //hiên thị ra màn hình dòng message với màu mình truyền vào 
    public static void WriteLine(String message, String color)
    {
        System.out.println(color + message);
        System.out.print(TEXT_RESET);
    }

        public static int inputInt(String label, String labelColor)
    {
        //mục đích khi có lỗi nó sẽ ko chạy return, mà nó xuống thẳng catch rồi quay lên đầu vòng while nhập tiếp
        while(true){
            try
            {
                //xuống coi hàm inputString
                String value = inputString(label, labelColor);
                //ép chuổi sang số int
                int num = Integer.valueOf(value);
                return num;
            }
            catch(Exception NumberFormatException){
                //dòng hiển thị tại sao nó sai và thêm màu cho đẹp
                WriteLine("Enter a number please", TEXT_RED);
            }
        }
        
 
    }
        public static String inputString(String label, String labelColor)
    {
        //muốn không rối ở đây thì khi gọi hàm nên ở ý tham số của hàm mà truyền cho đúng nhá :))
        Write(label + ": ", labelColor);
        String value = SC.nextLine();
        return value; 
    }

}
    // tạo hàm main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tạo 2 đối tượng ''
        int numOfHCN = hoTro.inputInt("Nhap so luong hinh chu nhat", hoTro.TEXT_GREEN);
        HinhChuNhat[] hcns = new HinhChuNhat[numOfHCN];
        for(var i = 0; i < numOfHCN; i++){
            int length = hoTro.inputInt("Nhap chieu dai hinh chu nhat thu " + (i+1), hoTro.TEXT_BLUE);
            int width = hoTro.inputInt("Nhap chieu rong hinh chu nhat thu " +  (i+1), hoTro.TEXT_CYAN);
            HinhChuNhat hcn = new HinhChuNhat(length, width);
            hcns[i] = hcn;
        }
        for(var i=0; i<hcns.length;i++){
            hoTro.WriteLine("Chu vi và Dien tich cua HCN thu "+(i+1)+"\n" +hcns[i].toString() , hoTro.TEXT_YELLOW);
        }
        HinhChuNhat r1 = new HinhChuNhat(10, 5);
        HinhChuNhat r2 = new HinhChuNhat(15, 8);

        // Hiển thị thông tin của hai đối tượng
        // System.out.println("Chu vi và Dien tich cua HCN thu 1");
        hoTro.WriteLine("Chu vi và Dien tich cua HCN thu 1", hoTro.TEXT_YELLOW);
        r1.hienThiThongTin();
        System.out.println();
        //System.out.println("Chu vi và Dien tich cua HCN thu 2");
        hoTro.WriteLine("Chu vi và Dien tich cua HCN thu 2\n" +r2.toString() , hoTro.TEXT_RED);

        // r2.hienThiThongTin();
        System.out.println();
        // Nhập mảng hình chữ nhật
        System.out.print("Nhap so luong Hinh Chu Nhat: ");
        int n = sc.nextInt();
        HinhChuNhat[] danhSach = new HinhChuNhat[n];

        // Nhập thông tin cho HCN
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap hinh chu nhat thu " + (i + 1) + ":");
            // dùng constructor mặc định
            danhSach[i] = new HinhChuNhat(); 
            // truyền Scanner sc
            danhSach[i].nhap(sc); 
        }

        // Hiển thị thông tin các HCN đã nhập
        System.out.println("\nThong tin cac Hinh Chu Nhat:");
        for (int i = 0; i < n; i++) {
            System.out.println("Hinh thu " + (i + 1) + "");
            danhSach[i].hienThiThongTin();
        }
    }
}
