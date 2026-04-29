package main;

import java.util.Scanner;

import model.Account;
import service.ATMService;
import view.ConsoleView;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// Sample ATM account
		Account account = new Account("1", "123456", 100000);

		// Create objects
		ATMService atmService = new ATMService();
		ConsoleView consoleView = new ConsoleView();

		// ===== LOGIN SECTION =====
		System.out.print("Enter Account Number: ");
		String accountNumber = scanner.nextLine();

		System.out.print("Enter PIN: ");
		String pin = scanner.nextLine();

		boolean isAuthenticated = atmService.authenticate(account, accountNumber, pin);

		// ===== LOGIN VALIDATION =====
		if (isAuthenticated) {
			consoleView.showLoginSuccess();
			boolean running = true;
			// ===== ATM MENU LOOP =====
			while (running) {
				consoleView.showMenu();
				// Validate menu input

				if (!scanner.hasNextInt()) {
					System.out.println("Invalid input! Please enter a number.");
					scanner.nextLine();
					continue;
				}
				int choice = scanner.nextInt();
				switch (choice) {
				// ===== CHECK BALANCE =====
				case 1:
					double balance = atmService.checkBalance(account);
					System.out.println("Total Balance: " + balance);
					break;
				// ===== WITHDRAW =====
				case 2:
					System.out.print("Enter Withdraw Amount: ");
					if (!scanner.hasNextDouble()) {
						System.out.println("Invalid input! Please enter a number.");
						scanner.nextLine();
						break;
					}
					double withdrawAmount = scanner.nextDouble();
					// Prevent negative or zero amount
					if (withdrawAmount <= 0) {
						System.out.println("Amount must be greater than 0!");
						break;
					}
					boolean withdrawSuccess = atmService.withdraw(account, withdrawAmount);
					if (withdrawSuccess) {
						System.out.println("Withdraw Successful!");
						System.out.println("New Balance: " + atmService.checkBalance(account));
					} else {
						System.out.println("Insufficient Balance!");
					}
					// ===== DEPOSIT =====
				case 3:
					System.out.print("Enter Deposit Amount: ");
					// Validate numeric input
					if (!scanner.hasNextDouble()) {
						System.out.println("Invalid input! Please enter a number.");
						scanner.nextLine();
						break;
					}
					double depositAmount = scanner.nextDouble();
					// Prevent negative or zero amount
					if (depositAmount <= 0) {
						System.out.println("Amount must be greater than 0!");
						break;
					}
					atmService.deposit(account, depositAmount);
					System.out.println("Deposit Successful!");
					System.out.println("New Balance: " + atmService.checkBalance(account));
					break;
				// ===== EXIT =====
				case 4:
					System.out.println("Thank you for using ATM!");
					running = false;
					break;
				// ===== INVALID MENU =====
				default:
					System.out.println("Invalid choice!");
				}
				System.out.println();
			}
		} else {
			consoleView.showLoginFail();
		}
		// Close Scanner
		scanner.close();

	}
}
