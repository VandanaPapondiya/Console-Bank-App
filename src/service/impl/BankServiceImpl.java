package service.impl;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import exceptions.InsufficientFundsException;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.BankService;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;


import java.time.LocalDateTime;
import java.util.*;

public class BankServiceImpl implements BankService {
     private final AccountRepository accountRepository=new AccountRepository();
     private final TransactionRepository transactionRepository=new TransactionRepository();
     private final CustomerRepository customerRepository=new CustomerRepository();

    @Override
    public String openAccount(String name,String email,String accountType,String phoneNumber) {
        String customerId = UUID.randomUUID().toString();

        //Create customer object and save it to the repository
        Customer customer=new Customer(customerId,name,email,phoneNumber);
        customerRepository.save(customer);

        //Change later --> 10 account already exists than + 1 =AC11
       // String accountNumber = UUID.randomUUID().toString();
        int size=accountRepository.findAll().size()+1;
        //accountNumber String ko is trike se format kijiye jiski starting AC se ho or uske baad part 6 digit ka hona chiye including temp value if temp=11 than account number is AC000011
        String accountNumber=String.format("AC%06d",size);

        Account account=new Account(accountNumber, customerId,0.0,accountType);
        accountRepository.save(account);
        return accountNumber;
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note){
            Account account = accountRepository.findByNumber(accountNumber);
            if (account == null) {
                throw new AccountNotFoundException("Account not found");
            }
            account.setBalance(account.getBalance() + amount);
            Transaction transaction=new Transaction(UUID.randomUUID().toString(),Type.DEPOSIT,accountNumber,amount, LocalDateTime.now(),note);
            transactionRepository.add(transaction);
    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
            Account account = accountRepository.findByNumber(accountNumber);
            if (account == null) {
                throw new AccountNotFoundException("Account not found");
            }
            if(account.getBalance() <amount){
                throw new InsufficientFundsException("Insufficient balance");
            }
            account.setBalance(account.getBalance() - amount);
            Transaction transaction=new Transaction(UUID.randomUUID().toString(),Type.WITHDRAWAL,accountNumber,amount, LocalDateTime.now(),note);
            transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String from, String to, Double amount, String note) {
        if(from.equals(to)){
            throw new RuntimeException("Cannot transfer to the same account");
        }
        Account fromAccount = accountRepository.findByNumber(from);
        if (fromAccount == null) {
            throw new AccountNotFoundException("From account not found");
        }
        Account toAccount = accountRepository.findByNumber(to);
        if (toAccount == null) {
            throw new AccountNotFoundException("To account not found");
        }
        if(fromAccount.getBalance() <amount){
            throw new InsufficientFundsException("Insufficient balance");
        }
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);
        Transaction fromtransaction=new Transaction(UUID.randomUUID().toString(),Type.TRANSFER_OUT,from,amount, LocalDateTime.now(),note);
        transactionRepository.add(fromtransaction);
        Transaction totransaction=new Transaction(UUID.randomUUID().toString(),Type.TRANSFER_IN,to,amount, LocalDateTime.now(),note);
        transactionRepository.add(totransaction);

    }

    @Override
    public List<Transaction> getAccountStatement(String accountNumber) {
        return transactionRepository.findByAccount(accountNumber);
    }

    @Override
    public List<Account> searchAccountsByCustomerName(String name) {
     String query=(name==null) ? "" : name.toLowerCase();
     List<Account> result=new ArrayList<>();
     for(Customer c:customerRepository.findAll()){
       if(c.getName().toLowerCase().contains(query))
           result.addAll(accountRepository.findByCustomerId(c.getId()));
     }
     result.sort(Comparator.comparing(Account::getAccountNumber));
     return result;
    }

}
