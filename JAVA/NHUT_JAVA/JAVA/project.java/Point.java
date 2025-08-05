// Sau khi đã tạo GeographicFigure và ICalculate.
// Bây giờ, các em được yêu cầu tạo một lớp đặt tên là Point (Điểm)chứa:
// + 2 thuộc tính int x, int y để chứa tọa độ của một điểm (1 điểm sẽ gồm tọa độ x và y đúng ko?)
// + Một constructor 2 tham số để khởi tạo giá trị của điểm tọa độ.


public class Point {
    // 2 thuộc tính int x, int y
    private int x;
    private int y;

    // Một constructor 2 tham số để khởi tạo giá trị của điểm tọa độ.
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // get, set của x
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }

    // get, set của y
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
}