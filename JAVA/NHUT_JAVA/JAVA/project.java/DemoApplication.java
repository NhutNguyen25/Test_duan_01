// Tạo một lớp đặt tên DemoApplication. Mục đích của lớp này là để tạo đối tượng và test chương trình.
// Trong lớp này hãy lần lượt tạo các đối tượng Point, Circle, Cylinder,
// rồi gọi các phương thức để kiểm tra thông tin trả về.

import java.util.function.BiFunction;

public class DemoApplication {
    public static void main(String[] args) {
    Point p = new Point(0, 0);

    Cylinder cy = new Cylinder(3, 10, p);
    System.out.printf("Cylinder: " + cy.display());
    System.out.println();
    Circlee ci = new Circlee(3, p);
    System.out.printf("Circle:   " +ci.display());
    useCalculator((a, b) -> a + b, 10, 5);
    useCalculator((a, b) -> a * b, 10, 5);
    useCalculator((a, b) -> a / b, 10, 5);
    useCalculator((a, b) -> a - b, 10, 5);
    }
    public static void useCalculator(BiFunction<Integer, Integer, Integer> operation, int a, int b) {
        int result = operation.apply(a, b);
        System.out.println("Kết quả: " + result);
    }

}