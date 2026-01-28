import java.util.Scanner;

public class Circle {
    private double radius;
    
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập bán kính: ");
        this.radius = scanner.nextDouble();
    }
    
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    
    public boolean isBigCircle() {
        return getArea() > 100;
    }
    
    // Getters and Setters
    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }
}