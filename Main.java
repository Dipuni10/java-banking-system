
public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("John Doe", 5000);
        account.deposit(1500);
        account.withdraw(2000);
        account.displayBalance();
    }
}
