package com.ecommerce.skypaytest1bankingservice;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Account implements AccountService {

    private int balance;
    private ArrayList<Transaction> transactions;

    // utilisé pour stocker la date temporairement
    private Date currentDate;

    public Account() {
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    // méthode pour définir la date avant appel de deposit() ou withdraw()
    public void setOperationDate(Date date) {
        this.currentDate = date;
    }

    @Override
    public void deposit(int amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive");

        balance += amount;
        transactions.add(new Transaction(amount, currentDate, balance));
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive");

        if (amount > balance)
            throw new IllegalArgumentException("Insufficient balance");

        balance -= amount;
        transactions.add(new Transaction(-amount, currentDate, balance));
    }

    @Override
    public void printStatement() {
        System.out.println("DATE       || AMOUNT || BALANCE");

        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");

        //L’affichage des transactions du plus récent vers le plus ancien
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            System.out.println(
                    df.format(t.getDate()) + " || " +
                            t.getAmount() + "   || " +
                            t.getBalanceAfterOperation()
            );
        }
    }
}
