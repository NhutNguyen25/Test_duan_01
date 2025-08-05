// // getNumberOfCircle(): để trả về số lượng các đối tượng circle đã tạo
// // toString(): ghi đè lại phương thức toString của lớp Object để trả về thông tin của đối tượng Circle như sau:
// // {Circle: [radius = ..., color= ...]}. Ví dụ: {Circle: 
// // [radius = 1.0, color = red]}
// // getArea(): trả về diện tích của hình tròn
// // String getListCirleInfo(Circle [] list): để trả về thông tin của từng đối tượng circle trong mảng.
// // Ví dụ nếu em có Circle [] list = new Circle[2] ; sau đó nếu em gọi getListCirleInfo(list) thì phương thức này sẽ trả về :
// // {Circle: [radius = ..., color= ...],
// // Circle: [radius = ..., color= ...]}
// package NHUT_JAVA.JAVA;
// public class HinhTron {
//     // tạo thuộc tính
//     private double radius = 1.0;
//     private String color = "blue";
//     private static int count = 0;
    
//     //constructor không tham số
//     public HinhTron (){
//         count++;
//     }
//     public HinhTron (
//         double radius, 
//         String color)
//     {
//        setRadius(radius);
//        setColor(color);
//         count++;
//     }
//     // set, get của radius
//     public double getRadius() {
//         return this.radius;
//     }
//     public void setRadius(double radius) {
//         double defaultValue = 10;
//         //  if( (radius < 0) || (radius > 1000)){
//         //     this.radius = defaultValue;
//         //     return; 
//         //  }
//         if(!isValidRadis(radius)){
//             this.radius = defaultValue;
//             return; 
//         }
//         this.radius = radius;
//     }
//     private boolean isValidRadis(double radius){
//         return  (radius < 0) || (radius > 1000);
//     }
//     // set, get của color
//     public String getColor() {
//         return color;
//     }
//     public void setColor(String color) {
//         this.color = color;
//     }

//     // trả về sl đã nhập getNumberOfCircle()
//     public static int getCount() {
//         return count;
//     }
//     public int getNumberOfCircle(){
//         return getCount();
//     }
    
//     //toString 
//     @Override
//     public String toString() {
//         // {Circle: [radius = ..., color= ...]}.
//         return Circle: [radius=..., color=...];
//     }
// }

