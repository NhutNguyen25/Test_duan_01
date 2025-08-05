
// package NHUT_JAVA.JAVA;

// import java.io.Console;
// import java.lang.reflect.Field;

// abstract class Shape {
//     private static int count = 0;
//     public Shape() {
//         count++;
//     }
//     public abstract double getArea();
//     public static int getCount(){
//         return count;
//     }

//     protected String BuildStringClass(){
//         StringBuilder result = new StringBuilder();
//         result.append(this.getClass().getSimpleName()).append(" { ");

//         Field[] fields = this.getClass().getDeclaredFields();
//         for (int i = 0; i < fields.length; i++) {
//             fields[i].setAccessible(true);
//             try {
//                 result.append(fields[i].getName())
//                     .append(" : ")
//                     .append(fields[i].get(this));
//                 if (i < fields.length - 1) {
//                     result.append(", ");
//                 }
//             } catch (IllegalAccessException e) {
//                 e.printStackTrace();
//             }
//         }
//             result.append(" }");
//         return result.toString();
//     }
//         @Override
//     public String toString() {   
//         return BuildStringClass();
//     }

// }
// public class EXCricle extends Shape{
//     // 3 thuộc tính
//     private float radius = 1.0f;
//     private String color = "blue";
//     private String color2 = "red";
//      private String color3 = "red";
//     final static float PI = 3.14f;
//     // Constructor 
//     public EXCricle(){
//         super();
//     }

//     public EXCricle(float radius, String color){
//         super();
//         setColor(color);
//         setRadius(radius);
//     }
//     // set,get của radius
//     public void setRadius(float radius) {
//         float defaultValue = 10;
//         if(!isValidRadius(radius)) {
//             this.radius = defaultValue;
//         }
//         this.radius = radius;
//     }  
//     private boolean isValidRadius(float radius){
//         return radius < 100 || radius > 0;
//     }
//     public double getRadius (){
//         return radius;
//     }
//     // set,get của color
//     public void setColor(String color) {
//         this.color = color;
//     }
//     public String getColor() {
//         return color;
//     }
//     // getNumberOfCircle(): để trả về số lượng các đối tượng circle đã tạo
//     public int getNumberOfCircle(){
//        return getCount();
//     }
//     // getArea(): trả về diện tích của hình tròn
//     // @Override
//     // public double getArea() {
//     //     return (radius * radius * PI);
//     // }
//     // toString(): ghi đè lại phương thức toString của lớp Object
//     // String getListCirleInfo(Circle [] list): để trả về thông tin của từng đối tượng circle trong mảng.
//     // Ví dụ nếu em có Circle [] list = new Circle[2] ; sau đó nếu em gọi getListCirleInfo(list)
//     // thì phương thức này sẽ trả về : {Circle: [radius = ..., color= ...],
//     // Circle: [radius = ..., color= ...]}
    



//     public static void main(String[] args) {
//         EXCricle c = new EXCricle(20, "red");
//         EXCricle c1 = new EXCricle(20, "red");
//         System.out.println(c.getNumberOfCircle());
//         System.out.println(c);
//     }
// }
