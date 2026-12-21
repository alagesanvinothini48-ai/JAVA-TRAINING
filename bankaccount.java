public class bankaccount {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposit:" + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdraw:" + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void displaybalance() {
        System.out.println("Balance amount:" + balance);
    }

    public static void main(String[] args) {
        bankaccount b1 = new bankaccount();
        b1.deposit(50000);
        b1.withdraw(20000);
        b1.displaybalance();
    }
}
