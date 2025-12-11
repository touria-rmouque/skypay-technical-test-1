package com.ecommerce.skypaytest1bankingservice;
import java.util.Date;

public class Transaction {
    private int amount;
    private Date date;
    private int balanceAfterOperation;

    public Transaction(int amount, Date date, int balanceAfterOperation) {
        this.amount = amount;
        this.date = date;
        this.balanceAfterOperation = balanceAfterOperation;
    }

    public int getAmount() { return amount; }
    public Date getDate() { return date; }
    public int getBalanceAfterOperation() { return balanceAfterOperation; }
}
