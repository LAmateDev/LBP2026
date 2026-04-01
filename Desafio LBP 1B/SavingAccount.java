public class SavingAccount extends BankAccount{

    public SavingAccount(int num, double balance){
        super(num, balance);
    }

    public void YieldInterest(double tax){
        this.balance = this.balance * tax + this.balance;
    }
}
