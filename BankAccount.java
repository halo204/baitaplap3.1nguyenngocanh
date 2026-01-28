public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    
    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Nạp tiền thành công. Số dư hiện tại: " + balance);
        } else {
            System.out.println("Số tiền nạp phải lớn hơn 0");
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Rút tiền thành công. Số dư hiện tại: " + balance);
            return true;
        } else {
            System.out.println("Không đủ tiền hoặc số tiền không hợp lệ");
            return false;
        }
    }
    
    public double checkBalance() {
        return balance;
    }
    
    public void display() {
        System.out.println("STK: " + accountNumber + " - Chủ tài khoản: " + ownerName + " - Số dư: " + balance);
    }
    
    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}