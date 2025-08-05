// Bạn là một lập trình viên đang phát triển một ứng dụng cho trường trung học Marie Curie.
// Tính diện tích, thể tích của các hình khác nhau, hiển thị thông tin trên màn hình.
// Bạn cần làm theo hướng dẫn bên dưới để xây dựng ứng dụng đúng.
// Tạo một lớp trừu tượng có tên là GeometricFigure  chứa:
// Một biến thể hiện: Kiểu chuỗi.
// Một hàm tạo chỉ có một tham số để khởi tạo giá trị kiểu của mỗi  GeometricFigure    


public abstract class GeometricFigure {
    // Một biến thể hiện: Kiểu chuỗi.
    protected String type;
    // Một hàm tạo chỉ có một tham số để khởi tạo giá trị kiểu của mỗi  GeometricFigure    
    public GeometricFigure(String type) {
    this.type = type;
    }
}

