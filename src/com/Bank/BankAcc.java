package com.Bank;
 
public class BankAcc {
	private String accountNumber;
	private String accountHolderName;
	private double balence;
	private String accountType;
	public BankAcc(String accountNumber, String accountHolderName, double balence, String accountType) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balence = balence;
		this.accountType = accountType;
		
		if(balence<1000) {
			this.balence = 1000.0;
		}else {
			this.balence= balence;
		}
		
	}
	
	
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		if(accountHolderName == null || accountHolderName.trim().isEmpty()) {
			System.out.println("Error: ACcountHolder name can't be empty!!");
		}else {
			this.accountHolderName = accountHolderName;
			System.out.println("AccountHolder name updated Successfully!!");
		}
	}
	public double getBalence() {
		return balence;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		if(accountType.equalsIgnoreCase("savings") || accountType.equalsIgnoreCase("current")) {
			this.accountType = accountType;
			System.out.println("account type updated to: " + accountType);
		}else {
			System.out.println("Error: Account type must be 'Savings or Current'!!");
		}
	}
	
	public boolean deposit(double amount) {
		if(amount>0 && amount<50000) {
			balence+=amount;
			System.out.println("Amount deposited successfully, New Balence: " + balence);
			return true;
		}else {
			System.out.println("Error: Deposit amount must be positive and less that 50000 per transaction!!");
			return false;
		}
		
	}
	
	public boolean withdraw(double amount) {
		if(amount>0) {
			if(amount-balence>=1000) {
				balence-=amount;
				System.out.println("WithdrwanAmount Successfull, Remaining balence: " + balence);
				return true;
			}else{
				System.out.println("Error: Insufficient Balence MIOnimum 1000 must be maintained!!");
				return false;
			}
		}else {
			System.out.println("Error: Withdrawl amount must be positive!!");
			return false;
		}
	}
	
	public void displayAccountInfo() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder Name: " + accountHolderName);
		System.out.println("Account Balence: " + balence);
		System.out.println("Account Type: " + accountType);
 
	}
	
}