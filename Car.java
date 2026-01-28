public class Car {
    private String brand;
    private String model;
    private int speed;
    
    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.speed = 0;
    }
    
    public void accelerate(int value) {
        if (value > 0) {
            speed += value;
            System.out.println("Tăng tốc " + value + " km/h. Tốc độ hiện tại: " + speed);
        }
    }
    
    public void brake(int value) {
        if (value > 0) {
            speed -= value;
            if (speed < 0) {
                speed = 0;
            }
            System.out.println("Giảm tốc " + value + " km/h. Tốc độ hiện tại: " + speed);
        }
    }
    
    public void displayStatus() {
        System.out.println("Model: " + model + " - Speed: " + speed);
    }
    
    public boolean isOverSpeed() {
        return speed > 100;
    }
    
    // Getters and Setters
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
}