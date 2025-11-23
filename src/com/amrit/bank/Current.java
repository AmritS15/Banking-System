package com.amrit.bank;

public class Current extends Account {

	private double overdraftLimit;

	public Current(String accountNumber, double balance, double overdraftLimit) {
		super(accountNumber, balance);
		this.overdraftLimit = overdraftLimit;
	}

	@Override
	public boolean withdraw(double amount) {
		if (balance - amount >= -overdraftLimit) {
			balance -= amount;
			transactions.add("Withdrawn: " + amount + ", New balance: " + balance);
			return true;
		}
		return false;
	}
}
