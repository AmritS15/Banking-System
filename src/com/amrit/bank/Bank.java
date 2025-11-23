package com.amrit.bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {

	private List<Account> accounts;

	public Bank() {
		accounts = new ArrayList<>();
	}

	public void addAccount(Account account) {
		accounts.add(account);
	}

	public Account findAccount(String accountNumber) {
		for (Account acc : accounts) {
			if (acc.getAccountNumber().equals(accountNumber)) {
				return acc;
			}
		}
		return null;
	}

	public void showAllAccounts() {
		for (Account acc : accounts) {
			System.out.println(acc);
		}
	}

	public List<Account> getAccounts() {
		return new ArrayList<>(accounts);
	}

	public List<Account> getAllAccounts() {
		return new ArrayList<>(accounts);
	}
}
