package service;


import domain.Account;
import domain.Transaction;

import java.util.List;
import java.util.Map;

//With the help of interface we can derive the blueprint and the design for the future
// implementation of the service. It allows us to define the contract for the service
// without worrying about the actual implementation details. This promotes loose coupling and makes it easier
// to change the implementation in the future without affecting the clients that use the service.
// Additionally, it allows for multiple implementations of the same service, which can be useful for testing or for
// providing different versions of the service for different use cases.
public interface BankService {
    String openAccount(String name,String email, String accountType, String phoneNumber);
    List<Account> listAccounts();

    void deposit(String accountNumber, Double amount, String deposit);

    void withdraw(String accountNumber, Double amount, String withdrawal);

    void transfer(String from, String to, Double amount, String transfer);

    List<Transaction> getAccountStatement(String accountNumber);

    List<Account> searchAccountsByCustomerName(String name);
}
