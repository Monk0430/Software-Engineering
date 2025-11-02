package Task4;

public class SavingsAccount extends BankAccount {
    private double interestRate; // годовая ставка в %

    public SavingsAccount(String accountNumber, String owner, double initialBalance, double interestRate) {
        super(accountNumber, owner, initialBalance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = balance * interestRate / 100 / 12; // ежемесячно
        balance += interest;
        System.out.printf("Начислены проценты: %.2f. Новый баланс: %.2f%n", interest, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.printf("Снято: %.2f. Остаток: %.2f%n", amount, balance);
            return true;
        } else {
            System.out.println("Недостаточно средств!");
            return false;
        }
    }
}