package service;

import model.Account;

public class ATMService {
	// Authenticate account information.
	public boolean authenticate(Account account, String accountNumber, String pin) {
		return account.getAccountNumber().equals(accountNumber) && account.getPin().equals(pin);
	}

	// Return current account balance.
	public double checkBalance(Account account) {
		return account.getBalance();
	}

	// Deposit money into account.
	public void deposit(Account account, double amount) {
		// Validate positive amount
		if (amount > 0) {
			account.setBalance(account.getBalance() + amount);
		}
	}

	// Withdraw money from account
	public boolean withdraw(Account account, double amount) {
		// Validate withdraw amount and balance
		if (amount > 0 && account.getBalance() >= amount) {
			account.setBalance(account.getBalance() - amount);
			return true;
		}
		return false;
	}
}