// Tạo một lớp Cylinder kế thừ Circle, lớp này chứa:
// + Thuộc tính  height là chiều cao hình trụ
// + Một constructor để khởi tạo hình trụ
// + Một phương thức getVolume() để trả về thể tích hình trụ
// + Ghi đè 3 phương thức double getArea(), String getType()  and String display() để trả về giá trị tương ứng.


public class Cylinder extends Circlee{
    private double height;

    // constructor 
    public Cylinder (double radius, double height, Point point ){
        super(radius, point);
        this.height = height;
    }

    // get
    public double getHeight() {
    return height;
    }
    // thể tích
    public double getVolume() {
        double volume =  super.getArea() * height;
        return hamLamTronThapPhan(volume, 2);
    }

    // getArea
    @Override
    public double getArea(){
    // Sđ, Sxq, Stp -> vì hình trụ có 2 đáy nên phải *2 sđ
        double Sđ = super.getArea(); 
        double Sxq = 2 * Math.PI * getRadius() * height; 
        double Stp = (2 * Sđ) + Sxq; 
        // area = 207.31644926058522
        // area * 100 => 20731.644926058522
        // round => 20732
        // /100 => 207.32
        // return Math.round(area * 100.0) / 100.0;
        return hamLamTronThapPhan(Stp, 2);
    }      
    
    // tạo hàm làm tròn dauThapPhan + chữ số muốn hiển thị sau dấu .
    private double hamLamTronThapPhan(double value, int dauThapPhan){
            double LamTron = Math.pow(10, dauThapPhan);
            return Math.round(value * LamTron) / LamTron;
    }
    
    // trả về kiểu type
    @Override
    public String getType (){   
        return "Cylinder";
    }

    // display
    @Override
    public String display() { 
        return "Type: " + getType() + ", Radius: " + getRadius() + ", Height: " + height +
               ", Area: " + getArea() + ", Volume: " + getVolume();

    }   
}
