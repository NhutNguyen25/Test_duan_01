package NHUT_JAVA.JAVA;
public class Cricle2 {
    // 3 thuộc tính
    private float radius = 1.0f;
    private String color = "blue";
    final static float PI = 3.14f;
    public static int count = 0;

    // Constructor 
    public Cricle2(){
        count++ ;
    }
    public Cricle2(float radius, String color){
        this.radius = radius;
        this.color = color;
        count++;
    }
        // set,get của radius
    public void setRadius(float radius) {
        float defaultValue = 10;
        if(!isValidRadius(radius)) {
            this.radius = defaultValue;
        }
        this.radius = radius;
    }  
    private boolean isValidRadius(float radius){
        return radius > 100 || radius < 0;
    }
    public double getRadius (){
        return radius;
    }
    // set,get của color
    public void setColor(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    // getNumberOfCircle(): để trả về số lượng các đối tượng circle đã tạo
    public static int getCount(){
        return count;
    }
    public int getNumberOfCircle(){
       return getCount();
    }
    // toString()
    @Override
    public String toString() {
        //  {Circle: [radius = 1.0, color = red]}
        return "{Circle: [radius = " +radius+ ", color = " +color+ "]}";

    }
    // getArea(): trả về diện tích của hình tròn
    public double getArea() {
        return (radius * radius * PI);
    }
    // Hiển thị thông tin
    public void hienThiThongTin() {
        System.out.printf("Ban kinh = %.2f, Mau sac = %s\n", radius, color);
        System.out.printf("Dien tich = %.2f\n", getArea()); 
    }
}






