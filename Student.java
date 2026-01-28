import java.util.Scanner;

public class Student {
    private String id;
    private String name;
    private double score;
    
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        this.id = scanner.nextLine();
        System.out.print("Nhập tên: ");
        this.name = scanner.nextLine();
        System.out.print("Nhập điểm: ");
        this.score = scanner.nextDouble();
    }
    
    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Score: " + score);
    }
    
    public boolean isPass() {
        return score >= 5;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
}