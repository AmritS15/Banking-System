package com.amrit.bank;

public class Savings extends Account {

	private double interestRate;

	public Savings(String accountNumber, double balance, double interestRate) {
		super(accountNumber, balance);
		this.interestRate = interestRate;
	}

	public void addMonthlyInterest() {
		double interest = balance * interestRate / 12;
		balance += interest;
		transactions.add("Monthly interest added: " + interest + ", New balance: " + balance);
	}
}
