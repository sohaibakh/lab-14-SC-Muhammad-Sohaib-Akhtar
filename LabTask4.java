class BankAccount {
    private int balance = 1000;

    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited: " + amount + " | Balance: " + balance);
    }

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName()
                    + " withdrew: " + amount + " | Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " insufficient balance!");
        }
    }

    public int getBalance() {
        return balance;
    }
}

class Client extends Thread {
    private BankAccount account;

    Client(BankAccount account) {
        this.account = account;
    }

    public void run() {
        account.deposit(200);
        account.withdraw(150);
    }
}

public class LabTask4 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread c1 = new Client(account);
        Thread c2 = new Client(account);
        Thread c3 = new Client(account);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
