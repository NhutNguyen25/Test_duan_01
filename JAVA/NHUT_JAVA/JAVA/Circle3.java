// Circle
// -radius:double = 1.0
// -color:String = "red"
// +Circle()
// +Circle(radius: double)
// +getRadius(): double
// +getArea(): double
// +toString(): String

package NHUT_JAVA.JAVA;
public class Circle3 {
    protected double radius = 1.0;
    protected String color = "red";
    final static float PI = 3.14f;
// tạo constructor
    public Circle3() {
    }
    public Circle3(double radius) {
        this.radius = radius;
    }
// get và set Radius
    public double getRadius() {
        return this.radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
// tinh dt
    public double getArea() {
        return (radius * radius * PI);
    }
// ghi đè  
    @Override
    public String toString() {
        //  1.0 , red
        return (+ this.radius + " , "+ this.color);
    }
}

    
