
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount {
    // Поля класса (Задание 1 и Доп. задание 2)
    private String ownerName;
    private int balance;
    private LocalDateTime openingDate;
    private boolean isBlocked;
    private String number;

    // Конструктор (Задание 2 и Доп. задание 2)
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isBlocked = false;
        this.number = generateAccountNumber();
    }

    // Метод генерации случайного 8-значного номера (Доп. задание 2)
    private String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // Пополнение счета (Задание 3)
    public boolean deposit(int amount) {
        if (this.isBlocked || amount <= 0) {
            return false;
        }
        this.balance += amount;
        return true;
    }

    // Снятие денег (Задание 3 и 4)
    public boolean withdraw(int amount) {
        if (this.isBlocked || amount <= 0 || amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        return true;
    }

    // Перевод денег на другой счет (Задание 3 и 4)
    public boolean transfer(BankAccount otherAccount, int amount) {
        if (this.isBlocked || otherAccount == null || otherAccount.isBlocked()) {
            return false;
        }
        if (amount <= 0 || amount > this.balance) {
            return false;
        }

        this.balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    // Геттеры для проверки состояния полей
    public String getOwnerName() { return ownerName; }
    public int getBalance() { return balance; }
    public LocalDateTime getOpeningDate() { return openingDate; }
    public boolean isBlocked() { return isBlocked; }
    public String getNumber() { return number; }

    public void setBlocked(boolean blocked) { this.isBlocked = blocked; }

    // Вывод информации о счете (Доп. задание 1)
    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", openingDate=" + openingDate +
                ", isBlocked=" + isBlocked +
                ", number='" + number + '\'' +
                '}';
    }

    // Сравнение счетов на основе уникального номера (Доп. задание 3)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount javaAccount = (BankAccount) o;
        return Objects.equals(number, javaAccount.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}