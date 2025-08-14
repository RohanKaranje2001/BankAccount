package Main;

public class SavingsAccount extends Account {
    private float interestRate;

    public SavingsAccount(String accountHolder, float initialBalance, float interestRate) {
        super(accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(float amount) {
        super.deposit(amount);
        System.out.println("(Savings Account Bonus Feature)");
    }

    public void addInterest() {
        float interest = getBalance() * interestRate / 100;
        super.deposit(interest);
        System.out.println("Interest added: " + interest);
    }
}
