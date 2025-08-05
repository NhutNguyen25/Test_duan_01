// Square
// +Square()
// +Square(side:double)
// +Square (side: double,color:String, filled: boolean)
// +getSide(): double
// +setSide(side:double):void

// +setWidth(side:double):void
// +setLength(side:double):void
// +toString(): String
package NHUT_JAVA.JAVA;
public class Square4class extends Rectangle4class {
    // constructor
    public Square4class (){
        // call constructor rectangle
        super();
    }
    public Square4class (double side){
        // call constructor rectangle 2side(width, length) 
        super(side, side);
    }
    public Square4class (double side, String color, boolean filled){
        // call constructor rectangle 2side, color, fiffed
        // public Rectangle(double width, double length, String color, boolean filled)
        super(side, side, color, filled);
    }
    // get, set
    public double getSide (){
        // có getWidth or Length vì hình vuông 4 cạnh = nhau
        return getLength();
    }
    public void setSide (double side){
        // Đặt cả width và length
        setWidth(side); 
        setLength(side);
    }
    // vì hình vuông thì width = length = side và ngược lại làm hành vi mặc định
    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);
    }
    @Override
    public void setLength(double side) {
        super.setLength(side);
        super.setWidth(side);
    }
    // +toString(): String
    @Override
    public String toString() {
        //  side, color, filled
        return ("Square: side = " +getSide()+ ", color = " +color+ ", filled = " +filled);
    }
}