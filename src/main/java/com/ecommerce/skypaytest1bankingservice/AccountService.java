package com.ecommerce.skypaytest1bankingservice;
public interface AccountService {
    void deposit(int amount);
    void withdraw(int amount);
    void printStatement();
}

