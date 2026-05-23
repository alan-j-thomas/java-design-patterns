package com.design_patterns.solid_principles.singleresponsibility;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Account account = new Account();
        account.setAccountNumber(123);
        account.setFirstName("Alan");
        account.setTotalAmount(BigDecimal.valueOf(10000));
        AccountOperations accountOperations = new AccountOperations();
        accountOperations.addAccount(account);

        TransactionOperations transactionOperations = new TransactionOperations();
        transactionOperations.deposit(BigDecimal.valueOf(100), 123);

        System.out.println(accountOperations.getAccount(123));
    }
}
