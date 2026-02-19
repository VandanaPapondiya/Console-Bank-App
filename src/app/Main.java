package app;
import domain.Account;
import service.BankService;
import service.impl.BankServiceImpl;

import java.util.*;

public class Main {
public static void main(String ar[]){
    Scanner sc=new Scanner(System.in);
    BankService bankService=new BankServiceImpl();
    System.out.println("Welcome to Console Bank");
    boolean running=true;
    //preformated string to print menu options
    //this concept is called text block and it was introduced in java 15

    while(running) {
        System.out.println("""
                1. Open Account
                2. Deposit
                3. Withdraw
                4. Transfer
                5. Account Statement
                6. List of Accounts
                7. Search Account by Customer name
                8. Exit
                """);

        System.out.println("CHOOSE:");
        String choice = sc.nextLine();
        System.out.println("CHOICE: " + choice);
        switch (choice){
            case "1" -> openAccount(sc,bankService);
            case "2" -> deposit(sc,bankService);
            case "3" -> withdraw(sc,bankService);
            case "4" -> transfer(sc,bankService);
            case "5" -> accountStatement(sc,bankService);
            case "6" -> listAccounts(sc,bankService);
            case "7" -> searchAccountByCustomerName(sc,bankService);
            case "8" -> running=false;
        }
    }
}

    private static void openAccount(Scanner sc, BankService bankService) {
       System.out.println("Customer Name:");
       //leading and trailing spaces are removed using trim() method
       String name=sc.nextLine().trim();

       System.out.println("Customer Email:");
       String email=sc.nextLine().trim();

       System.out.println("Customer Phone Number:");
         String phoneNumber=sc.nextLine().trim();

       System.out.println("Account Type:");
         String accountType=sc.nextLine().trim();

       System.out.println("Initial deposit (optional, blank for 0):");
         String amountStr=sc.nextLine().trim();
         if(amountStr.isBlank()){
             amountStr="0";
         }
         Double initial=Double.valueOf(amountStr);

       String accountNumber=bankService.openAccount(name,email,accountType,phoneNumber);
       if(initial>0){
              //deposit initial amount to the account
              bankService.deposit(accountNumber,initial,"Initial Deposit");
       }
       System.out.println("Account opened successfully. Account Number: " + accountNumber);


    }

    private static void deposit(Scanner sc,BankService bankService) {
      System.out.println("Account Number:");
      String accountNumber=sc.nextLine().trim();
      System.out.println("Amount: ");
      Double amount=Double.valueOf(sc.nextLine().trim());

      bankService.deposit(accountNumber,amount,"Deposit");
      System.out.println("Deposited");
    }

    private static void withdraw(Scanner sc,BankService bankService) {
        System.out.println("Account Number:");
        String accountNumber=sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount=Double.valueOf(sc.nextLine().trim());
        bankService.withdraw(accountNumber,amount,"Withdrawal");
        System.out.println("Withdrawal");
    }

    private static void transfer(Scanner sc,BankService bankService) {
        System.out.println("From Account:");
        String from=sc.nextLine().trim();
        System.out.println("To Account: ");
        String to=sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount=Double.valueOf(sc.nextLine().trim());

        bankService.transfer(from,to,amount,"Transfer");
        System.out.println("Transfer successful");
    }


    private static void accountStatement(Scanner sc,BankService bankService) {
        System.out.println("Account Number:");
        String accountNumber=sc.nextLine().trim();
        bankService.getAccountStatement(accountNumber).forEach(t -> {
            System.out.println(t.getTimestamp()+"|"+t.getType()+"|"+t.getAmount()+"|"+t.getNote());
        });
    }

    private static void listAccounts(Scanner sc, BankService bankService) {
      bankService.listAccounts().forEach(a -> {
          System.out.println("Account Number: " + a.getAccountNumber()+ "|"+a.getAccountType()+"|"+a.getBalance());
      });
    }

    private static void searchAccountByCustomerName(Scanner sc,BankService bankService) {
        System.out.println("Customer Name:");
        String name=sc.nextLine().trim();
        List<Account> list=bankService.searchAccountsByCustomerName(name);
        for(Account a:list){
            System.out.println("Account Number: " + a.getAccountNumber()+ "|"+a.getAccountType()+"|"+a.getBalance());
        }
    }


}
