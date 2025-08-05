
public class Cylinder {
    // Với các thuộc tính chiều cao, bán kính và màu sắc. 
    private int height = 5;
    private float radius = 1.0f;
    private String color = "red";
    final static float PI = 3.14f;

    // set,get của height
    public void setHeight(int height) {
        double defaultValue = 10;
        if( (height < 0) || (height > 1000)){
            this.height = (int) defaultValue;
            return; 
        }
        this.height = height;
    }
    public int getHeight() {
        return this.height;
    }
    // set,get của radius
    public void setRadius(float radius) {
        double defaultValue = 4;
        if( (radius < 0) || (radius > 1000)){
            this.radius = (float) defaultValue;
            return; 
        }   
        this.radius = radius;
    }
    public float getRadius() {
        return this.radius;
    }
    // set,get của color
    public void setColor(String color) {
        this.color = color;
    }
    public String getColor() {
        return this.color;
    }

    // Các constructors.
    public Cylinder() {
    }
    public Cylinder(int height, float radius, String color) {
        this.height = height;
        this.radius = radius;
        this.color  = color;
    }

    // Phương thức  trả về thông tin của 1 hình trụ gồm: bán kính, màu sắc, chiều cao.
    @Override
    public String toString() {
        return "Ban kinh: " +radius+ ", Mau sac: " +color+ ", Chieu cao: " +height;
    }
    
    // Phương thức trả về thông tin của một mảng các hình trụ.
    public String getInfoCylinder(Cylinder[] list) {
    String result = "";
    for (int i = 0; i < list.length; i++) {
        result = result + list[0].toString();
    }
    return result;
}
    // Phương thức tính và trả về diện tích toàn phần hình trụ.
    // 2π r h + 2π r².
    public double getArea() {
        return ((2*PI*radius*height) + (2*PI*(radius*radius)));
    }
}


