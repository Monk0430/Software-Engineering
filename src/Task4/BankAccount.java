package Task4;

public abstract class BankAccount {
    protected String accountNumber;
    protected double balance;
    protected String owner;

    public BankAccount(String accountNumber, String owner, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Внесено: %.2f. Баланс: %.2f%n", amount, balance);
        }
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] — %.2f руб.", getClass().getSimpleName(), accountNumber, balance);
    }
}