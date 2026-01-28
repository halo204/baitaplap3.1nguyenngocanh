import java.util.Scanner;

public class Rectangle {
    private double length;
    private double width;
    
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        this.length = scanner.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        this.width = scanner.nextDouble();
    }
    
    public double getArea() {
        return length * width;
    }
    
    public double getPerimeter() {
        return 2 * (length + width);
    }
    
    public void display() {
        System.out.println("Length: " + length + " - Width: " + width);
    }
    
    // Getters and Setters
    public double getLength() { return length; }
    public void setLength(double length) { this.length = length; }
    
    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
}