public class BankAccount{
    protected int num;
    protected double balance;

    public BankAccount(int num, double balance){
        this.num = num;
        this.balance = balance;
    }

    public void deposit(double value){
        this.balance += value;
    }

    public boolean withdraw(double value){
        if (this.balance > value){
            this.balance -= value;

            return true;
        }

        return false;
    }

    public void getBalance(){
        String formatValue = String.format("Total Balance: R$%.2f\n", this.balance);
        System.out.print(formatValue);
    }
}