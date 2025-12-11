package com.ecommerce.skypaytest1bankingservice;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) throws Exception {

        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");

        Account account = new Account();

        account.setOperationDate(df.parse("10-01-2012"));
        account.deposit(1000);

        account.setOperationDate(df.parse("13-01-2012"));
        account.deposit(2000);

        account.setOperationDate(df.parse("14-01-2012"));
        account.withdraw(500);

        account.printStatement();
    }
}
