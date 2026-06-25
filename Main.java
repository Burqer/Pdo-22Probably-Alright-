public class Main {
    public static void main(String[] args) {
        // Создание тестовых объектов
        BankAccount account1 = new BankAccount("Иван Иванов");
        BankAccount account2 = new BankAccount("Петр Петров");

        System.out.println("--- Исходное состояние счетов ---");
        System.out.println(account1);
        System.out.println(account2);

        System.out.println("\n--- Тестирование deposit ---");
        System.out.println("Пополнение account1 на 5000: " + account1.deposit(5000));
        System.out.println("Текущий баланс account1: " + account1.getBalance());

        System.out.println("\n--- Тестирование withdraw ---");
        System.out.println("Снятие 2000 с account1: " + account1.withdraw(2000));
        System.out.println("Попытка снять 4000 с account1 (ошибка превышения лимита): " + account1.withdraw(4000));
        System.out.println("Текущий баланс account1: " + account1.getBalance());

        System.out.println("\n--- Тестирование transfer ---");
        System.out.println("Перевод 1500 с account1 на account2: " + account1.transfer(account2, 1500));
        System.out.println("Попытка перевести 2000 с account1 на account2 (ошибка лимита): " + account1.transfer(account2, 2000));

        System.out.println("\n--- Финальное состояние счетов ---");
        System.out.println(account1);
        System.out.println(account2);

        System.out.println("\n--- Тестирование блокировки ---");
        account1.setBlocked(true);
        System.out.println("Попытка пополнения заблокированного счета account1: " + account1.deposit(1000));
    }
}