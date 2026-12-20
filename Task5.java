import java.util.Scanner;

class BankAccount {
    private final String accountNumber;
    private int balance;

    BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    int getBalance() {
        return balance;
    }
}

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int initialBalance = scanner.nextInt();
        BankAccount account = new BankAccount("ACC-001", initialBalance);

        while (scanner.hasNext()) {
            String operation = scanner.next();
            if (!scanner.hasNextInt()) {
                break;
            }
            int amount = scanner.nextInt();

            if (operation.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (operation.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.getBalance());
        scanner.close();
    }
}
