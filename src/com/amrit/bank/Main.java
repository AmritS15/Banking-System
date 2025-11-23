package com.amrit.bank;

import java.util.Scanner;

public class Main {

	private static Bank bank = new Bank();
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// Sample accounts
		bank.addAccount(new Savings("S001", 1000, 0.02));
		bank.addAccount(new Current("C001", 500, 200));

		boolean running = true;
		while (running) {
			printMenu();
			int choice = getIntInput("Enter choice: ");
			switch (choice) {
			case 1:
				deposit();
				break;
			case 2:
				withdraw();
				break;
			case 3:
				showBalance();
				break;
			case 4:
				showAllAccounts();
				break;
			case 5:
				addMonthlyInterest();
				break;
			case 6:
				showTransactions();
				break;
			case 0:
				running = false;
				System.out.println("Exiting system. Goodbye!");
				break;
			default:
				System.out.println("Invalid choice, try again.");
			}
		}

		scanner.close();
	}

	private static void printMenu() {
		System.out.println("\n=== Bank Menu ===");
		System.out.println("1. Deposit");
		System.out.println("2. Withdraw");
		System.out.println("3. Show account balance");
		System.out.println("4. Show all accounts");
		System.out.println("5. Add monthly interest to savings accounts");
		System.out.println("6. Show account transactions");
		System.out.println("0. Exit");
	}

	private static int getIntInput(String prompt) {
		System.out.print(prompt);
		while (!scanner.hasNextInt()) {
			System.out.print("Please enter a number: ");
			scanner.next();
		}
		int value = scanner.nextInt();
		scanner.nextLine(); // consume newline
		return value;
	}

	private static double getDoubleInput(String prompt) {
		System.out.print(prompt);
		while (!scanner.hasNextDouble()) {
			System.out.print("Please enter a valid number: ");
			scanner.next();
		}
		double value = scanner.nextDouble();
		scanner.nextLine(); // consume newline
		return value;
	}

	private static String getStringInput(String prompt) {
		System.out.print(prompt);
		return scanner.nextLine();
	}

	private static void deposit() {
		String accNo = getStringInput("Enter account number: ");
		Account acc = bank.findAccount(accNo);
		if (acc != null) {
			double amount = getDoubleInput("Enter amount to deposit: ");
			acc.deposit(amount);
			System.out.println("Deposited " + amount + ". New balance: " + acc.getBalance());
		} else {
			System.out.println("Account not found.");
		}
	}

	private static void withdraw() {
		String accNo = getStringInput("Enter account number: ");
		Account acc = bank.findAccount(accNo);
		if (acc != null) {
			double amount = getDoubleInput("Enter amount to withdraw: ");
			if (acc.withdraw(amount)) {
				System.out.println("Withdrawn " + amount + ". New balance: " + acc.getBalance());
			} else {
				System.out.println("Insufficient funds or overdraft limit exceeded.");
			}
		} else {
			System.out.println("Account not found.");
		}
	}

	private static void showBalance() {
		String accNo = getStringInput("Enter account number: ");
		Account acc = bank.findAccount(accNo);
		if (acc != null) {
			System.out.println("Balance: " + acc.getBalance());
		} else {
			System.out.println("Account not found.");
		}
	}

	private static void showAllAccounts() {
		bank.showAllAccounts();
	}

	private static void addMonthlyInterest() {
		for (Account acc : bank.getAccounts()) {
			if (acc instanceof Savings) {
				((Savings) acc).addMonthlyInterest();
				System.out.println("Interest added to account " + acc.getAccountNumber());
			}
		}
	}

	private static void showTransactions() {
		String accNo = getStringInput("Enter account number: ");
		Account acc = bank.findAccount(accNo);
		if (acc != null) {
			System.out.println("Transaction history for " + acc.getAccountNumber() + ":");
			for (String t : acc.getTransactions()) {
				System.out.println(t);
			}
		} else {
			System.out.println("Account not found.");
		}
	}
}
