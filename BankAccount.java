// BankAccount.java
public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0; // saldo awal
    }

    // Getter untuk ownerName
    public String getOwnerName() {
        return ownerName;
    }

    // Getter untuk balance
    public double getBalance() {
        return balance;
    }

    // Method deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Jumlah deposit harus lebih besar dari 0.");
        } else {
            balance += amount;
            System.out.println("Deposit berhasil: " + amount);
        }
    }

    // Method withdraw
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Error: Saldo tidak cukup.");
        } else if (amount <= 0) {
            System.out.println("Error: Jumlah penarikan harus lebih besar dari 0.");
        } else {
            balance -= amount;
            System.out.println("Penarikan berhasil: " + amount);
        }
    }
}
