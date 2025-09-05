/*
 * Author: Zacarias Urbina 
 * Date: 9/16/2024
 * Course: Programmin II 
 * 
 * Course Description: 
 * This program will be a replica of a banking system 
 *
 */

import java.util.Scanner;

public class BankingSystem {

    private static double balance = 1000.0;
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            
            System.out.println("\nWelcome to SimpleBank!");
            System.out.println("1. Check Balance");
            System.out.println("2. Make a Deposit");
            System.out.println("3. Make a Withdrawal");
            System.out.println("4. Exit");
            System.out.print("Please select an option: ");

            int number = in.nextInt();

            if (number == 1) {
                checkBalance();
            } 
            else if (number == 2) {
                makeDeposit(in);
            } 
            else if (number == 3) {
                makeWithdrawal(in);
            } 
            else if (number == 4) {
                System.out.println("Goodbye!");
                exit = true;
            } 
            else {
                System.out.println("Wrong input. Please choose an option between 1-4.");
            }
        }
    }
    private static void checkBalance() {
        System.out.printf("Your balance is: $%.2f%n", balance);
    }

    private static void makeDeposit(Scanner scanner) {
        System.out.print("Enter the deposit amount: ");
        double depositAmount = scanner.nextDouble();

        if (depositAmount > 0) {
            balance += depositAmount;
            System.out.printf("You've  deposited $%.2f. Your new balance is: $%.2f%n", depositAmount, balance);
        } else {
            System.out.println("Invalid deposit amount. Please enter a positive value.");
        }
    }

    private static void makeWithdrawal(Scanner scanner) {
        System.out.print("Enter the withdrawal amount: ");
        double withdrawalAmount = scanner.nextDouble();

        if (withdrawalAmount > 0) {
            if (withdrawalAmount <= balance) {
                balance -= withdrawalAmount;
                System.out.printf("You have withdrawn $%.2f. Your new balance is: $%.2f%n", withdrawalAmount, balance);
            } else {
                System.out.println("Insufficient funds. You cannot withdraw more than your current balance.");
            }
        } 
        else {
            System.out.println("Invalid withdrawal amount. Please enter a positive value.");
        }
    }
}
