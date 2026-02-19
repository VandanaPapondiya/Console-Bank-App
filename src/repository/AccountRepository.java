package repository;

import domain.Account;

import java.util.*;

public class AccountRepository {
    //key: accountNumber, value: account Objects
    public Map<String, Account> accountByNumber = new HashMap<>();

    public void save(Account account) {
        accountByNumber.put(account.getAccountNumber(), account);
    }
    public List<Account> findAll(){
        return new ArrayList<>(accountByNumber.values());
    }

    public Account findByNumber(String accountNumber) {
        return accountByNumber.get(accountNumber);
    }

    public List<Account> findByCustomerId(String customerId) {
        List<Account> result=new ArrayList<>();
        for(Account a:accountByNumber.values()){
            if(a.getCustomerId().equals(customerId)){
                result.add(a);
            }
        }
        return result;
    }
}
