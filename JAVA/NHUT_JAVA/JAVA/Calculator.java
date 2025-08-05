// Các em được yêu cầu xây dựng một lớp đặt tên là Calculator, lớp này tại thời điểm hiện tại không có thuộc tính
// chỉ có các phương thức thực hiện các phép + . - , *, /. Cụ thể như sau.
// 1. static float tong(float num1, float num2): trả về tổng của num1 + num2
// 2. static float tong(float num1, float num2, float num3): trả về tổng của num1 + num2 + num3
// 3. static float tong(float[] nums] : trả về tổng các số của mảng nums
// 4. static float hieu(float num1, float num2): trả về hiệu của num1 -  num2
// 5. static float hieu(float num1, float num2, float num3): trả về hiệu của num1 - num2 - num3
// 6. static float hieu(float[] nums] : trả về hiệu các số của mảng nums
// Tương tự vậy, hãy xây dựng các phương thức để tính và tích số và thương số.
// Sau đó, xây dựng lớp TestCalculator để chạy chương trình.
// Bước 1: Vẽ class diagram
// Bước 2. Viết chương trình Java
package NHUT_JAVA.JAVA;
public class Calculator {
    public static float tong(double num1, double num2){
        return (float) (num1 + num2);
    }
    public static float tong(float num1, float num2, float num3){
        return (num1 + num2 + num3);
    }
    public static float tong(float[] nums) {
        float tong = 0;
        int i = 0;
        while( i < nums.length){
            tong = tong + nums[i];
            i++;
        }
        return tong;
    }
    public static float hieu(float num1, float num2){
        return (num1 - num2);
    } 
    public static float hieu(float num1, float num2, float num3){
        return (num1 - num2 - num3);
    }   
    public static float hieu(float[] nums) {
        float hieu = 0;
        int i = 0;
        while( i < nums.length){
            hieu = hieu + nums[i];
            i++;
        }
        return hieu;
    }
    public static float tich(float num1, float num2){
        return (num1 * num2);
    }
    public static float tich(float num1, float num2, float num3){
        return (num1 * num2 * num3);
    }
    public static float tich(float[] nums) {
        float tich = 0;
        int i = 0;
        while( i < nums.length){
            tich = tich + nums[i];
            i++;
        }
        return tich;
    }
    public static float thuong(float num1, float num2){
        return (num1 / num2);
    }
    public static float thuong(float num1, float num2, float num3){
        return (num1 / num2 / num3);
    }
    public static float thuong(float[] nums) {
        float thuong = 0;
        int i = 0;
        while( i < nums.length){
            thuong = thuong + nums[i];
            i++;
        }
        return thuong;
    }
}
