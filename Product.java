import java.util.Scanner;

public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
    
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập ID sản phẩm: ");
        this.id = scanner.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        this.name = scanner.nextLine();
        System.out.print("Nhập giá: ");
        this.price = scanner.nextDouble();
        System.out.print("Nhập số lượng: ");
        this.quantity = scanner.nextInt();
    }
    
    public double getTotalPrice() {
        return price * quantity;
    }
    
    public void discount(double percent) {
        if (percent > 0 && percent <= 100) {
            price = price * (1 - percent / 100);
            System.out.println("Đã áp dụng giảm giá " + percent + "%");
        } else {
            System.out.println("Phần trăm giảm giá không hợp lệ");
        }
    }
    
    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Price: " + price + " - Quantity: " + quantity);
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}