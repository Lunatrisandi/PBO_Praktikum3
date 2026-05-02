public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", "Luna");

        System.out.println("Pemilik akun: " + account.getOwnerName());
        System.out.println("Saldo awal: " + account.getBalance());

        // Uji deposit positif
        account.deposit(500);
        System.out.println("Saldo sekarang: " + account.getBalance());

        // Uji deposit negatif
        account.deposit(-100);
        System.out.println("Saldo sekarang: " + account.getBalance());

        // Uji withdraw melebihi saldo
        account.withdraw(1000);
        System.out.println("Saldo sekarang: " + account.getBalance());

        // Uji withdraw valid
        account.withdraw(200);
        System.out.println("Saldo sekarang: " + account.getBalance());
    }
}
