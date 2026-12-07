public class ClubWallet{

    public static double deposit(double balance, double amount) {
        if (amount > 0) {
            balance += amount;
        }
        return balance;
    }

    public static double withdraw(double balance, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
        return balance;
    }

    public static void main(String[] args) {
        double balance_1 = 100.0;
        double balance_2 = 50.0;

        balance_1 = deposit(balance_1, 40.0);
        balance_1 = withdraw(balance_1, 25.0);
        System.out.println("Wallet 1 Final Balance: " + balance_1);

        balance_2 = deposit(balance_2, 100.0);
        balance_2 = withdraw(balance_2, 200.0);
        System.out.println("Wallet 2 Final Balance: " + balance_2);
    }
}