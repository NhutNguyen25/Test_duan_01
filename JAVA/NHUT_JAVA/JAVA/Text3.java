package NHUT_JAVA.JAVA;
public class Text3 {
    public static void main(String[] args) {
        // tạo đối tượng Cylinder3 bán kính 3.0 và chiều cao 6.0
        Cylinder3 cylinder = new Cylinder3(3.0, 6.0);

        // in thông tin của hình trụ
        System.out.println(cylinder.toString());

        // in thể tích của hình trụ
         System.out.printf("%.2f\n" ,cylinder.getVolume());
}   
}
    
    