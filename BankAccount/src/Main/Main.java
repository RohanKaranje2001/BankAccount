package Main;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter account holder name: ");
		String name = sc.nextLine();
		System.out.print("Enter initial balance: ");
		float balance = sc.nextFloat();
		System.out.print("Enter interest rate: ");
		float rate = sc.nextFloat();

		SavingsAccount acc = new SavingsAccount(name, balance, rate);

		int choice;
		do {
			System.out.println("\n--- Bank Menu ---");
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. Check Balance");
			System.out.println("4. Add Interest");
			System.out.println("5. Show Transaction History");
			System.out.println("6. Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter deposit amount: ");
				acc.deposit(sc.nextFloat());
				break;
			case 2:
				System.out.print("Enter withdrawal amount: ");
				acc.withdraw(sc.nextFloat());
				break;
			case 3:
				acc.checkBalance();
				break;
			case 4:
				acc.addInterest();
				break;
			case 5:
				acc.showTransactions();
				break;
			case 6:
				System.out.println("Thank you for banking with us!");
				break;
			default:
				System.out.println("Invalid choice!");
			}
		} while (choice != 6);

		// sc.close();
	}
}
