import java.util.*;

public class Task5 {
    static class BankAccount {
        int accountNumber;
        int balance;
        BankAccount(int accountNumber, int balance) { this.accountNumber = accountNumber; this.balance = balance; }
        void deposit(int amount) { balance += amount; }
        void withdraw(int amount) { if (amount <= balance) balance -= amount; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount(1, sc.nextInt());
        while (sc.hasNext()) {
            String op = sc.next();
            int amount = sc.nextInt();
            if (op.equals("deposit")) acc.deposit(amount);
            else if (op.equals("withdraw")) acc.withdraw(amount);
        }
        System.out.println(acc.balance);
    }
}
