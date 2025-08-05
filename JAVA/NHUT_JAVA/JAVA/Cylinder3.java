// Cylinder
// -height: double = 1.0
// +Cylinder()
// +Cylinder (radius:double)
// +Cylinder (radius: double, height:double)
// +getHeight(): double
// +getVolume(): double

package NHUT_JAVA.JAVA;
public class Cylinder3 extends Circle3 {
    private double height = 1.0;
    final static float PI = 3.14f;
    // tạo constructor
    public Cylinder3() {
    // gọi constructor của Circle3
        super(); 
    }
    public Cylinder3(double radius) {
    // constructor với bán kính Cricle3
        super(radius);
    }
    // constructor với bán kính và chiều cao
    public Cylinder3(double radius, double height) {
        super(radius);
        this.height = height;
    }

    // set, get
    public void setHeight(double height) {
        this.height = height;
    }
    public double getHeight() {
        return this.height;
    }

    // tính V
    public double getVolume() {
        // V = πr²h
        return ((radius * radius) * height * PI);
    }
    // ghi đè phương thức toString
    @Override
    public String toString() {
        return "radius" + this.getRadius() + ", height" + this.height;
    }
}


