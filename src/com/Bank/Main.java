package com.Bank;
 
public class Main {
	public static void main(String[] args) {
		System.out.println("Default inputs from the code question.....");
		System.out.println("Creating Account...");
		BankAcc ac = new BankAcc("ACC12345", "Priya Sharma", 5000.0, "savings");
		ac.displayAccountInfo();
		
		System.out.println("Depositing amount 3000...");
		ac.deposit(3000.0);
		
		System.out.println("Withdraw Ammount 6500...");
		ac.withdraw(6500.0);
		
		System.out.println("Atemoting to wothdraw 1000...");
		ac.withdraw(1000.0);
		
		System.out.println("Atempting ti depostit 60000.0");
		ac.deposit(60000.0);
		
		System.out.println("updating the name: ");
		ac.setAccountHolderName("Priya sharma rao");
		
		System.out.println("Final account detaiols");
		ac.displayAccountInfo();
	}
}
 