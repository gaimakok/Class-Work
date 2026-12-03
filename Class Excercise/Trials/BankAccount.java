package Trials;


/* 1. Difference between a class and an object
    A class is a blueprint for creating objects. It defines the properties and behaviors that the objects of the class will have.

    Example of class
    public class BankAccount - 
    It will contain the balance, account name, owner, and methods to deposit, withdraw, and check balance.

    An object is an instance of a class. It has the properties and behaviors defined by the class.

    Example of object
    BankAccount myAccount = new BankAccount("Bank of Kigali", "Gai Agnes");
    It will create an object of the BankAccount class with the account name "Bank of Kigali" and "Gai Agnes" as the owner.
*/

// 2. Write a class Bank Account with fields accountNumber, ownerName, and balance, and the following methods: deposit, withdraw, printDetails().
public class BankAccount {

    // Fields
    int accountNumber;
    String ownerName;
    double balance;

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Print details method
    public void printDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }

    // Main Method
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();
        account1.accountNumber = 6663;
        account1.ownerName = "Gai Agnes";
        account1.balance = 30000;

        // Calling methods
        account1.deposit(5000);
        account1.withdraw(10000);

        
        // Print initial details
        account1.printDetails();
    }

   


}
