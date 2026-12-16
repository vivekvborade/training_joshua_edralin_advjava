//Create a BankAccount class with deposit and withdraw that rejects negative amounts

public class BankAccount {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(100.00, "Josh");
        System.out.println("Intital values: " + b1);
        System.out.println("Attempting invalid withdrawl and deposit amounts: ");
        b1.withdraw(-100.00);
        System.out.println(b1);
        b1.deposit(-100.00);
        System.out.println(b1);
        b1.withdraw(101.00);
        System.out.println(b1);

        System.out.println("Attempting valid withdrawals and deposits");
        b1.withdraw(50);
        System.out.println(b1);
        b1.deposit(100);
        System.out.println(b1);
    }

    private double balance;
    private String name;

    public BankAccount(double balance, String name) {
        this.balance = balance; 
        this.name = name;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            return;
        }

        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount < 0 || amount > this.balance) {
            return;
        }

        this.balance -= amount;
    }

    @Override
    public String toString() {
        return "Name: " + this.name + ", balance: " + this.balance;
    }

    


}
