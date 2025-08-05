// Các em được yêu cầu, tiếp tục
// Tạo một interface đặt tên là ICalculate chứa:
// + 3 abstract methods:
// String getType() # Mục đích là để sau này trả về kiểu hình học. Ví dụ như: Hình Tròn, Hình Vuông, ....
// double getArea() # Mục đích là để sau này trả về diện tích của hình nào đó
// String display().  # Mục đích là để sau này trả về thông tin mình mong muốn. Nó giống như toString(),
// nhưng đây là mình tự viết còn toString() là do mình kế thừa.

public interface ICalculate {
    // + 3 abstract methods
    String getType();

    double getArea();
    
    String display();
}


