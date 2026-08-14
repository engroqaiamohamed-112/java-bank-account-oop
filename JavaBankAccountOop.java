/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java.bank.account.oop;

class BankAccount {
    int accountNumber = 0;
    double balance = 0.0;
    static int numberOfAccounts = 0;

    BankAccount() {
        accountNumber = 0;
        balance = 0.0;
        numberOfAccounts++;
    }

    BankAccount(int accNum, double initialBalance) {
        accountNumber = accNum;
        balance = initialBalance;
        numberOfAccounts++;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void deposit(double amount, double bonus) {
        balance = balance + amount + bonus;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

public class JavaBankAccountOop {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(1001, 500.0);

        account1.deposit(200.0);
        account1.deposit(50.0, 10.0);
        account1.withdraw(150.0);

        System.out.println("Account Number: " + account1.accountNumber);
        System.out.println("Final Balance: $" + account1.balance);
        System.out.println("Total Number of Accounts: " + BankAccount.numberOfAccounts);
    }
}