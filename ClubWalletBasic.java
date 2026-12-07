public class ClubWalletBasic {
    private double balance;

    public ClubWalletBasic(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }

    public double getBalance() {
        return this.balance;
    }

    public static void main(String[] args) {
        ClubWalletBasic wallet1 = new ClubWalletBasic(100.0);
        ClubWalletBasic wallet2 = new ClubWalletBasic(50.0);

        wallet1.deposit(40.0);
        wallet1.withdraw(25.0);
        System.out.println("Wallet 1 Balance: " + wallet1.getBalance());

        wallet2.deposit(100.0);
        wallet2.withdraw(30.0);
        System.out.println("Wallet 2 Balance: " + wallet2.getBalance());
    }
}