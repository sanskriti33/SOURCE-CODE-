import java.util.ArrayList;

class Customer {
    private int customerId;
    private String name;
    private String phone;

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public int getCustomerId() {
        return customerId;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId +
               ", Name: " + name +
               ", Phone: " + phone;
    }
}

class Account {
    protected int accountNumber;
    protected Customer customer;
    protected double balance;

    public Account(int accountNumber, Customer customer, double balance) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs." + amount + " into Account " + accountNumber);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn Rs." + amount + " from Account " + accountNumber);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getAccountType() {
        return "General Account";
    }

    @Override
    public String toString() {
        return "Account No: " + accountNumber +
               ", Type: " + getAccountType() +
               ", Balance: Rs." + balance;
    }
}

class SavingsAccount extends Account {
    private double minimumBalance;

    public SavingsAccount(int accountNumber, Customer customer, double balance, double minimumBalance) {
        super(accountNumber, customer, balance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void deposit(double amount) {
        if (amount >= 100) {
            balance += amount;
            System.out.println("Rs." + amount + " deposited into Savings Account " + accountNumber);
        } else {
            System.out.println("Minimum deposit for Savings Account is Rs.100.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= minimumBalance) {
            balance -= amount;
            System.out.println("Rs." + amount + " withdrawn from Savings Account " + accountNumber);
        } else {
            System.out.println("Cannot withdraw. Minimum balance of Rs." + minimumBalance + " must be maintained.");
        }
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}

class LoanAccount extends Account {
    public LoanAccount(int accountNumber, Customer customer, double loanAmount) {
        super(accountNumber, customer, loanAmount);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance -= amount;
            if (balance < 0) {
                balance = 0;
            }
            System.out.println("Rs." + amount + " paid towards Loan Account " + accountNumber);
        } else {
            System.out.println("Invalid payment amount.");
        }
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawal is not allowed from Loan Account " + accountNumber);
    }

    @Override
    public String getAccountType() {
        return "Loan Account";
    }

    @Override
    public String toString() {
        return "Account No: " + accountNumber +
               ", Type: " + getAccountType() +
               ", Outstanding Loan: Rs." + balance;
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>();
        ArrayList<Account> accounts = new ArrayList<>();

        Customer c1 = new Customer(1, "Sanskriti", "9876543210");
        Customer c2 = new Customer(2, "Rahul", "9123456780");

        customers.add(c1);
        customers.add(c2);

        Account a1 = new SavingsAccount(101, c1, 5000, 1000);
        Account a2 = new LoanAccount(201, c1, 20000);
        Account a3 = new SavingsAccount(102, c2, 8000, 1500);

        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);

        a1.deposit(1000);
        a1.withdraw(2000);

        a2.deposit(5000);
        a2.withdraw(1000);

        a3.deposit(500);
        a3.withdraw(7500);

        System.out.println("\n========== CONSOLIDATED CUSTOMER ACCOUNT INFORMATION ==========\n");

        for (Customer customer : customers) {
            System.out.println(customer);

            boolean found = false;
            for (Account account : accounts) {
                if (account.getCustomer().getCustomerId() == customer.getCustomerId()) {
                    System.out.println("   " + account);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("   No accounts found.");
            }

            System.out.println();
        }
    }
}
