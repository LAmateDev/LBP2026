public class Main {
    public static void main(String[] args) {

        SavingAccount account1 = new SavingAccount(0, 1000);

        account1.withdraw(2000);
        account1.deposit(200.50);

        account1.getBalance();

        CurrentAccount current_account = new CurrentAccount(1, 1000, 500);

        current_account.withdraw(1200);

        current_account.getBalance();
    }
}
