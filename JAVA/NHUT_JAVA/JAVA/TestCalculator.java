package NHUT_JAVA.JAVA;
public class TestCalculator {
    public static void main(String[] args) {
        float[] numbers = {25, 30, 10};
        // Tổng
        System.out.println();
        System.out.println("Tong cua 2 so la: " + Calculator.tong(25, 30));
        System.out.println("Tong cua 3 so la: " + Calculator.tong(25, 30, 10));
        System.out.println("Tong cua mang la: " + Calculator.tong(numbers));
        System.out.println();
        // Hiệu
        System.out.println("Hieu cua 2 so la: " + Calculator.hieu(25, 30));
        System.out.println("Hieu cua 3 so la: " + Calculator.hieu(25, 30, 10));
        System.out.println("Hieu cua mang la: " + Calculator.hieu(numbers));
        System.out.println();
        // Tích
        System.out.println("Tich cua 2 so la: " + Calculator.tich(25, 30));
        System.out.println("Tich cua 3 so la: " + Calculator.tich(25, 30, 10));
        System.out.println("Tich cua mang la: " + Calculator.tich(numbers));
        System.out.println();
        // Thương
        System.out.println("Thuong cua 2 so la: " + Calculator.thuong(25, 30));
        System.out.println("Thuong cua 3 so la: " + Calculator.thuong(25, 30, 10));
        System.out.println("Thuong cua mang la: " + Calculator.thuong(numbers));
        System.out.println();
    }
}
