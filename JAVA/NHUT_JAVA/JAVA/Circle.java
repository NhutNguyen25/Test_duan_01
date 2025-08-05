// package NHUT_JAVA.JAVA;
// public class Circle {
//     private double radius = 1.0;
//     private String color = "red";
//     private String role = "admin";
//     final static float PI = 3.14f;
// // tạo constructor
//     public Circle() {
//     }
//     public Circle(double radius) {
//         this.radius = radius;
//     }
// // get và set Radius
//     public double getRadius() {
//         return this.radius;
//     }
//     public void setRadius(double radius){
//         if(radius>1000) {
//             System.err.println(",,,,");
//             return;
//         }
//         this.radius = radius;
//     }
// // get vad set color
//     public String getColor() {
//         if(!this.role.equals("admin")){
//             return "bạn bị cấm";
//         }
//         return this.color;
//     }
//     public void setRadius(String color){
//         if(color == null){
//             this.color = "blue";
//             return;
//         }
//         this.color = color;
//     }

//     public double getArea() {
//         return (radius * radius * PI);
//     }
//     public String display(){
//         System.out.print(radius +" "+ color);
//     }
//     public String getInforCricle(){
//         return (this.radius +" "+ this.color);
//     }
//     // thêm phương thức toString() để in ra gtri mà ko cần tạo hàm sau đó @Override ghi đè lại giá trị mới lên giá trị cũ
//     @Override
//     public String toString() {
//         // Your circle is: radius = 10.0 and color is red
//         return "Your circle is: radius = "+radius+ " and color is "+color;
//     }
// }
//     //tôi có một đối tượng a, và tôi muốn in thông tin đối tượng a theo cú pháp system.out.print(a), chư không xây dụng hàm hienThiThongTin
//     //nhưngmà tostring là một phương thức mặc định của java, nó có thể được truy xuất bởi bất kỳ đối tượng của bất cứ class nào mình định nghĩa
//     //nó sẽ trả về một chuôi gì đó mình không ưu thích thứ mình muốn là thông tin của object a(a là con mèo)
//     //mình cần tạo một hàm toString khác và trả về chuổi "a là con mèo"
//     //sau khi dã tạo xong, mình cần sử dụng hàm toString mới này không phải là toString mặc định kia => mình cần ghi đè key word overidie

    


