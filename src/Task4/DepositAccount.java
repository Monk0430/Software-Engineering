package Task4;

import java.time.LocalDate;

public class DepositAccount extends BankAccount {
    private LocalDate lockUntil;

    public DepositAccount(String accountNumber, String owner, double initialBalance, int months) {
        super(accountNumber, owner, initialBalance);
        this.lockUntil = LocalDate.now().plusMonths(months);
        System.out.printf("Депозит открыт до: %s%n", lockUntil);
    }

    @Override
    public boolean withdraw(double amount) {
        if (LocalDate.now().isBefore(lockUntil)) {
            System.out.printf("Нельзя снять! Депозит заблокирован до %s%n", lockUntil);
            return false;
        }
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.printf("Снято с депозита: %.2f. Остаток: %.2f%n", amount, balance);
            return true;
        }
        System.out.println("Недостаточно средств!");
        return false;
    }
}