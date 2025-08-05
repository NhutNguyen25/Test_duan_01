// Circle
// #radius:double
// +Circle()
// +Circle(radius: double)
// +Circle(radius: double, color: String, filled:boolean)
// +getRadius(): double
// +setRadius (radius:double):void
// +getArea(): double
// +getPerimeter(): double
// +toString(): String

package NHUT_JAVA.JAVA;
public class Cricle4class extends Shape4class {
    protected double radius;
    // constructor
    public Cricle4class (){
        super();
    }
    public Cricle4class (double radius, String color, boolean filled){
    // gọi color và filled bên lớp Shape
        super(color, filled);
        this.radius = radius;
    }
    // get và set
    public double getRadius() {
        return this.radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // ghi đè trả về kq
    @Override
    public double getArea() {
        // dt cricle:  PI*r*r
        return (radius * radius * Math.PI);
    }
    @Override
    public double getPerimeter() {
        // cv Cricle: r*2*PI
        return (radius * 2 * Math.PI);
    }
    @Override
    public String toString() {
        return ("Circle: radius = " +radius+ ", " +super.toString());
    }

}
