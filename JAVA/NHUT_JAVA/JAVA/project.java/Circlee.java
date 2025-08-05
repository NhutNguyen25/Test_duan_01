// Tạo một lớp Cylinder kế thừ Circle, lớp này chứa:
// + Thuộc tính  height là chiều cao hình trụ
// + Một constructor để khởi tạo hình trụ
// + Một phương thức getVolume() để trả về thể tích hình trụ
// + Ghi đè 3 phương thức double getArea(), String getType()  and String display() để trả về giá trị tương ứng.


public class Circlee extends GeometricFigure implements ICalculate{
    private double radius;
    private Point point;
    final static float PI = 3.14f;

    // constructor
    public Circlee (double radius, Point point){
        super("Circle");
        this.radius = radius;
        this.point = point;

    }
    // get
    public double getRadius() {
        return radius;
    }
    public Point getPoint() { 
        return point; 
    }

    // tinh dt
    @Override
    public double getArea() {
        double area = radius * radius * PI;
        return lamTronThapPhan(area, 2); 
    }

    // Hàm làm tròn số thập phân
    private double lamTronThapPhan(double value, int soChuSoSauDauPhay) {
        double lamTron = Math.pow(10, soChuSoSauDauPhay);
        return Math.round(value * lamTron) / lamTron;
    }
    // trả về kiểu type
    @Override
    public String getType (){
        return "Circle";
    }
    // display
    @Override
    public String display() {
        return "Type: " + getType() + ", Radius: " + radius + ", Point: " + "x = " + point.getX() + " va y = " + point.getY() + ", Area: " + getArea();
}
}
