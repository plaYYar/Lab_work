package lab02;

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Иван Петров", 1000);
        System.out.println("Счёт: " + account);

        account.deposit(500);
        System.out.println("Пополнение на 500 руб.: баланс " + account.getBalance() + " руб.");

        if (account.withdraw(200)) {
            System.out.println("Снятие 200 руб.: баланс " + account.getBalance() + " руб.");
        }

        if (!account.withdraw(5000)) {
            System.out.println("Снятие 5000 руб.: отклонено (недостаточно средств), баланс "
                    + account.getBalance() + " руб.");
        }

        try {
            account.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Пополнение на -100 руб.: отклонено (" + e.getMessage() + ")");
        }

        // Так сделать нельзя: поле balance объявлено private.
        // account.balance = -1_000_000;

        System.out.println("Итог: " + account);
    }
}
