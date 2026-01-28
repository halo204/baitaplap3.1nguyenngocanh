import java.util.Scanner;

public class Book {
    private String title;
    private String author;
    private double price;
    private int year;
    
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tiêu đề sách: ");
        this.title = scanner.nextLine();
        System.out.print("Nhập tác giả: ");
        this.author = scanner.nextLine();
        System.out.print("Nhập giá: ");
        this.price = scanner.nextDouble();
        System.out.print("Nhập năm xuất bản: ");
        this.year = scanner.nextInt();
    }
    
    public void display() {
        System.out.println("Title: " + title + " - Author: " + author + " - Price: " + price + " - Year: " + year);
    }
    
    public boolean isExpensive() {
        return price > 200000;
    }
    
    public boolean isOldBook() {
        return year < 2015;
    }
    
    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
}