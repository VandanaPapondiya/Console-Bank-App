package repository;

import domain.Transaction;

import java.util.*;

public class TransactionRepository {
    // Key: AccountNumber, value: list of transaction
    private final Map<String, List<Transaction>> txByAccount=new HashMap<>();

    public void add(Transaction transaction) {
        //if the key is not present in the map then create a new list and add the transaction to that list and put the key value pair in the map otherwise if the key is already present in the map then get the list of transaction for that key and add the transaction to that list
        //lembda expression only execute when the key is not present in the map otherwise it will return the existing list of transaction for that key and add the transaction to that list
        txByAccount.computeIfAbsent(transaction.getAccountNumber(),k -> new ArrayList<>()).add(transaction);
    }

    public List<Transaction> findByAccount(String accountNumber) {
        return new ArrayList<>(txByAccount.getOrDefault(accountNumber, Collections.emptyList()));
    }
}
