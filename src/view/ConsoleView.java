package view;

public class ConsoleView {

	// Display ATM menu
	public void showMenu() {
		System.out.println("========= ATM =========");
		System.out.println("1. Check Balance");
		System.out.println("2. Withdraw");
		System.out.println("3. Deposit");
		System.out.println("4. Exit");
		System.out.println("=======================\r\n");
		System.out.println("Choose your option: ");
	}

	// Display login success message.
	public void showLoginSuccess() {
		System.out.println("Login successful!");
	}

	// Display login fail message.
	public void showLoginFail() {
		System.out.println("Invalid account number or PIN!");
	}
}
