import java.util.Scanner;

public class Employee {
    private String id;
    private String name;
    private double salary;
    
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập ID nhân viên: ");
        this.id = scanner.nextLine();
        System.out.print("Nhập tên nhân viên: ");
        this.name = scanner.nextLine();
        System.out.print("Nhập lương: ");
        this.salary = scanner.nextDouble();
    }
    
    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Salary: " + salary);
    }
    
    public double calculateTax() {
        if (salary > 10000000) {
            return salary * 0.1;
        }
        return 0;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}