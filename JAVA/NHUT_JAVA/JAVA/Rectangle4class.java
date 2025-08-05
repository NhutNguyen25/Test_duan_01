// Rectangle
// #width:double
// #length:double
// +Rectangle()
// +Rectangle(width:double, length:double)
// +Rectangle(width:double, length: double, color: String, filled: boolean)
// +getWidth(): double
// +setWidth (width:double):void
// +getLength(): double
// +setLength(legnth:double):void
// +getArea(): double
// +getPerimeter(): double
// +toString(): String
package NHUT_JAVA.JAVA;
public class Rectangle4class extends Shape4class {
    // thuộc tính
    protected double width;
    protected double length;
    protected String color;
    protected boolean filled;
    // construcort
    public Rectangle4class (){

    }
    public Rectangle4class (double width, double length){
        this.width = width;
        this.length = length;
    }
    public Rectangle4class (double width, double length, String color, boolean filled){
        // vì có 4 thuộc tính nên ta cần khai báo thêm 2 thuộc tính mới
        this.width = width;
        this.length = length;
        this.color = color;
        this.filled = filled;
    }
    // get, set
    public double getWidth (){
        return this.width;
    }
    public void setWidth (double width){
        this.width = width;
    }
    public double getLength (){
        return this.length;
    }
    public void setLength (double length){
        this.length = length;
    }
    // dt và cv
    public double getArea() {
        return (width * length);
    }
    public double getPerimeter() {
        return ((width + length) * 2);
    }
    // +toString(): String
    @Override
    public String toString() {
        // rộng, dài, cv và dt
        return ("Rectangle: width = " +this.width+ ", length = " +this.length+ ", area = " +this.getArea()+  ", perimeter = " +this.getPerimeter());

    }
}
