package com.financetracker;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("       FINANCE TRACKER");
        System.out.println("==============================");
    
        System.out.println("1. Add income");
        System.out.println("2. Add expense");
        System.out.println("3. Show balance");
        System.out.println("4. Exit");

        System.out.println("Choose a number of option: ");

        Scanner scanner = new Scanner(System.in);

        double balance = 0;

        while (true) {
            int option = scanner.nextInt();

            if (option == 4) {
                break;
            } else {
                switch (option) {

                    case 1: 
                    System.out.println("Enter the top-up amount: ");
                    int topUp = scanner.nextInt();
                    balance += topUp;
                    System.out.println("The operation was successful");
                    break;
        
                    case 2: 
                    System.out.println("Enter the withdrawal amount: ");
                    int withdrawal = scanner.nextInt();
                    if (withdrawal > balance) {
                        System.out.println("Insufficient funds");
                    } else {
                        balance -= withdrawal;
                        System.out.println("The operation was successful");
        
                    }
                    break;
                    case 3: 
                        System.out.println("Your balance: " + balance);
                        break;
                    case 4: 
                    System.out.println("Exit"); 
            }
        }
    }

    }
}
