// Shape
// #color:String Open with
// #filled:boolean
// +Shape()
// +Shape(color:String, filled:boolean)
// +getColor(): String
// +setColor(color: String):void
// +isFilled():boolean
// +setFilled (filled:boolean):void
// +toString(): String

package NHUT_JAVA.JAVA;
public abstract class Shape4class {
    protected String color;
    protected boolean filled;

    // +Shape()
    public Shape4class() {
    }
    // +Shape(color: String, filled: boolean)
    public Shape4class(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }
    // +getColor(): String
    public String getColor() {
        return color;
    }

    // +setColor(color: String): void
    public void setColor(String color) {
        this.color = color;
    }

    // +isFilled(): boolean
    public boolean isFilled() {
        return filled;
    }

    // +setFilled(filled: boolean): void
    public void setFilled(boolean filled) {
        this.filled = filled;
    }
    // mục đích để cho lớp con triển khai
    public abstract double getArea();
    public abstract double getPerimeter();
    
    // +toString(): String
    @Override
    public String toString() {
        return ("Shape: color = " +color+ ", filled = " +filled);
    }
}

