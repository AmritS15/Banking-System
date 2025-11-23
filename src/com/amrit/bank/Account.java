package com.amrit.bank;

import java.util.ArrayList;
import java.util.List;

public class Account {

	protected String accountNumber;
	protected double balance;
	protected List<String> transactions;

	public Account(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.transactions = new ArrayList<>();
		transactions.add("Account created with balance: " + balance);
	}

	public void deposit(double amount) {
		balance += amount;
		transactions.add("Deposited: " + amount + ", New balance: " + balance);
	}

	public boolean withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			transactions.add("Withdrawn: " + amount + ", New balance: " + balance);
			return true;
		}
		return false;
	}

	public double getBalance() {
		return balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public List<String> getTransactions() {
		return transactions;
	}

	@Override
	public String toString() {
		return accountNumber + " | Balance: " + balance;
	}

}
