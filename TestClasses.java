public class TestClasses {
    public static void main(String[] args) {
        System.out.println("=== TEST STUDENT CLASS ===");
        Student student = new Student();
        student.input();
        student.display();
        System.out.println("Pass: " + student.isPass());
        
        System.out.println("\n=== TEST RECTANGLE CLASS ===");
        Rectangle rectangle = new Rectangle();
        rectangle.input();
        rectangle.display();
        System.out.println("Area: " + rectangle.getArea());
        System.out.println("Perimeter: " + rectangle.getPerimeter());
        
        System.out.println("\n=== TEST EMPLOYEE CLASS ===");
        Employee employee = new Employee();
        employee.input();
        employee.display();
        System.out.println("Tax: " + employee.calculateTax());
        
        System.out.println("\n=== TEST CIRCLE CLASS ===");
        Circle circle = new Circle();
        circle.input();
        System.out.println("Area: " + circle.getArea());
        System.out.println("Perimeter: " + circle.getPerimeter());
        System.out.println("Big Circle: " + circle.isBigCircle());
        
        System.out.println("\n=== TEST BANK ACCOUNT CLASS ===");
        BankAccount account = new BankAccount("123456789", "Nguyen Van A", 1000000);
        account.display();
        account.deposit(500000);
        account.withdraw(200000);
        System.out.println("Balance: " + account.checkBalance());
        
        System.out.println("\n=== TEST PRODUCT CLASS ===");
        Product product = new Product();
        product.input();
        product.display();
        System.out.println("Total Price: " + product.getTotalPrice());
        product.discount(10);
        product.display();
        
        System.out.println("\n=== TEST CAR CLASS ===");
        Car car = new Car("Toyota", "Camry");
        car.displayStatus();
        car.accelerate(50);
        car.accelerate(60);
        System.out.println("Over Speed: " + car.isOverSpeed());
        car.brake(30);
        car.displayStatus();
        
        System.out.println("\n=== TEST BOOK CLASS ===");
        Book book = new Book();
        book.input();
        book.display();
        System.out.println("Expensive: " + book.isExpensive());
        System.out.println("Old Book: " + book.isOldBook());
    }
}