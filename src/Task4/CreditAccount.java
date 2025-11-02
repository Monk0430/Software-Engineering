package Task4;

public class CreditAccount extends BankAccount {
    private double creditLimit;

    public CreditAccount(String accountNumber, String owner, double creditLimit) {
        super(accountNumber, owner, 0);
        this.creditLimit = creditLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance + creditLimit >= amount) {
            balance -= amount;
            System.out.printf("Снято (в кредит): %.2f. Баланс: %.2f (лимит: %.2f)%n", amount, balance, creditLimit);
            return true;
        } else {
            System.out.println("Превышен кредитный лимит!");
            return false;
        }
    }

    public void repay(double amount) {
        deposit(amount);
    }
}