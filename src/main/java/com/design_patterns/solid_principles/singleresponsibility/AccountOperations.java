package com.design_patterns.solid_principles.singleresponsibility;

import java.util.HashMap;
import java.util.Map;

public class AccountOperations {

    private static Map<Integer, Account> accountMap = new HashMap<>();

    public void addAccount(Account account){
        accountMap.put(account.getAccountNumber(), account);
    }

    public void updateAccount(int accountNumber, Account account){
        accountMap.put(accountNumber, account);
    }

    public Account getAccount(int accountNumber){
        return accountMap.get(accountNumber);
    }

    /*
        This method is not valid here according to single responsibility because this class handles
        tasks related to Accounts. This method comes under transaction responsibility.
        So this should be removed!
     */

    public void deposit(int amount, int accountNumber){

    }
}
