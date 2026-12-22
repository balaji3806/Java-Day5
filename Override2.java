package DAY5;


import java.io.IOException;

class BankAccount {
    double balance = 10000;

    protected double withdraw(double amount) throws IOException {
        return balance - amount;
    }
}

class SavingsAccount extends BankAccount {
    public double withdraw(double amount) throws IOException {
        if (balance - amount >= 5000)
            balance = balance - amount;
        else
            System.out.println("Minimum balance 5000 required");

        return balance;
    }
}

class CurrentAccount extends BankAccount {
    public double withdraw(double amount) throws IOException {
        if (amount <= balance + 50000)
            balance = balance - amount;
        else
            System.out.println("Overdraft limit exceeded");

        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    public double withdraw(double amount) throws IOException {
        if (amount <= balance + 2000)
            balance = balance - amount;
        else
            System.out.println("Withdrawal not allowed");

        return balance;
    }
}

public class Override2 {
    public static void main(String[] args) throws IOException {

        BankAccount b;

        b = new SavingsAccount();
        System.out.println("Savings Balance: " + b.withdraw(3000));

        b = new CurrentAccount();
        System.out.println("Current Balance: " + b.withdraw(20000));

        b = new SeniorCitizenAccount();
        System.out.println("Senior Balance: " + b.withdraw(11000));
    }
}
