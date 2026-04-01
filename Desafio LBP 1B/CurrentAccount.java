public class CurrentAccount extends BankAccount{

    private double special_check_limit;

    public CurrentAccount(int num, double balance, double special_check_limit){
        super(num, balance);
        this.special_check_limit = special_check_limit;
    }
    
    @Override
    public boolean withdraw(double value){
        double max_value = this.balance + this.special_check_limit;

        if (max_value >= value){
            this.balance -= value;

            return true;
        }

        return false;
    }
}
