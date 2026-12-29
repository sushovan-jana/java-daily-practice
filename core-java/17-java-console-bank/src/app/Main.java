package app;

import java.util.Scanner;

import service.BankService;
import service.impl.BankServiceImpl;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		BankService bankService = new BankServiceImpl();
		System.out.println("Welcome to Console Bank");
		boolean running = true;
		while (running) {
			System.out.println("""
					1) Open Account
					2) Deposit
					3) Withdraw
					4) Transfer
					5) Account Statement
					6) List Accounts
					7) Search Account by Customer Name
					0) Exit
					""");
			System.out.println("CHOOSE: ");
			String choice = scanner.nextLine().trim();
			System.out.println("CHOICE: " + choice);

			switch (choice) {
			case "1" -> openAccount(scanner, bankService);
			case "2" -> deposit(scanner);
			case "3" -> withdraw(scanner);
			case "4" -> transfer(scanner);
			case "5" -> statement(scanner);
			case "6" -> listAccounts(scanner);
			case "7" -> searchAccounts(scanner);
			case "0" -> running = false;
			}

			scanner.close();
		}
	}

	private static Object openAccount(Scanner scanner, BankService bankService) {
		System.out.println("Customer Name: ");
		String name = scanner.nextLine().trim();
		System.out.println("Customer Email: ");
		String email = scanner.nextLine().trim();
		System.out.println("Account Type (SAVINGS/CURRENT): ");
		String type = scanner.nextLine().trim();
		System.out.println("Initial deposit (optional, blank for 0): ");
		String amountStr = scanner.nextLine().trim();
		Double initial = Double.valueOf(amountStr);
		
		bankService.openAccount(name, email, type);
		return null;
	}

	private static Object deposit(Scanner scanner) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object withdraw(Scanner scanner) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object transfer(Scanner scanner) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object statement(Scanner scanner) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object listAccounts(Scanner scanner) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object searchAccounts(Scanner scanner) {
		// TODO Auto-generated method stub
		return null;
	}
}
