package Task4;

import java.util.Scanner;

public class BankDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SavingsAccount savings = new SavingsAccount("SAV001", "Иван Иванов", 10000, 6);
        DepositAccount deposit = new DepositAccount("DEP001", "Мария Петрова", 50000, 6);
        CreditAccount credit = new CreditAccount("CRD001", "Пётр Сидоров", 30000);

        BankAccount[] accounts = {savings, deposit, credit};

        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("БАНКОВСКИЕ СЧЕТА");
            for (int i = 0; i < accounts.length; i++) {
                System.out.println((i+1) + ". " + accounts[i]);
            }
            System.out.println("4. Начислить % (накопительный)");
            System.out.println("5. Выйти");
            System.out.print("Выберите действие: ");

            int choice = sc.nextInt();
            if (choice == 5) break;

            BankAccount acc = choice <= 3 ? accounts[choice - 1] : null;

            if (choice == 4) {
                savings.addInterest();
                continue;
            }

            if (acc == null) continue;

            System.out.print("1. Внести | 2. Снять → ");
            int action = sc.nextInt();
            System.out.print("Сумма: ");
            double amount = sc.nextDouble();

            if (action == 1) {
                acc.deposit(amount);
            } else if (action == 2) {
                acc.withdraw(amount);
            }
        }

        System.out.println("Спасибо за использование!");
    }
}