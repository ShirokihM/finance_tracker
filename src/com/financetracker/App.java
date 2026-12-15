package com.financetracker;
import java.util.Scanner;
import java.time.LocalDate;
public class App {
    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("       FINANCE TRACKER");
        System.out.println("==============================");

        System.out.println("Choose a number of option: ");

        Scanner scanner = new Scanner(System.in);

        double balance = 0;
        double totalIncome = 0;
        double totalExpenses = 0;

        while (true) {

            System.out.println("1. Add income");
            System.out.println("2. Add expense");
            System.out.println("3. Show balance");
            System.out.println("4. Show incomes and expenses");
            System.out.println("5. Exit");
    
            int option = scanner.nextInt();

            if (option == 5) {
                break;
            }
                switch (option) {

                case 1: 
                    System.out.println("Enter the top-up amount: ");
                    double topUp = scanner.nextDouble();
                    if (topUp <= 0) {
                        System.out.println("Invalid operation");
                        break;
                    }
                    balance += topUp;
                    totalIncome += topUp;
                    System.out.println("The operation was successful");
                    break;
        
                case 2: 
                    System.out.println("Enter the withdrawal amount: ");
                    double withdrawal = scanner.nextDouble();
                if (withdrawal > balance) {
                    System.out.println("Insufficient funds");
                } else if (withdrawal < 0){
                    System.out.println("Insufficient funds");
                } else {
                    balance -= withdrawal;
                    totalExpenses += withdrawal;
                    System.out.println("The operation was successful");
                }
                break;

                case 3: 
                    System.out.println("Your balance: " + balance);
                    break;

                case 4:
                    System.out.println("Your total income: " + totalIncome);
                    System.out.println("Your total expenses: " + totalExpenses);
                    break;
                default :
                    System.out.println("You have choosen the wrong action"); 
                break;
        }
    }

    }
}

class Transaction {
    private double transactionAmount;
    private String transactionType;
    private String transactionCategory;
    // private private LocalDate transactionDate = LocalDate.now();


    public Transaction(double transactionAmount, String transactionType, String transactionCategory) {

        this.transactionAmount = transactionAmount;
        this.transactionType = transactionType;
        this.transactionCategory = transactionCategory;
        // this.transactionDate = transactionDate;
    }
}
