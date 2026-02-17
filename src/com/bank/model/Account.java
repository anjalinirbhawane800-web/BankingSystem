package com.bank.model;

public abstract class Account {
 private String AccountNumber;
 private String HolderName;
 protected double balance;
 
 
 
public Account(String accountNumber, String holderName, double balance) {
	super();
	AccountNumber = accountNumber;
	HolderName = holderName;
	this.balance = balance;
}
 
 
 public abstract double CalculateIntrest();
 
 public void deposit(double amount) {
	 if(amount<=0) {
	 throw new IllegalArgumentException("Deposit amount must be positive");
 }
	 balance+= amount;
}
 
 
 public void withdraw(double amount) {
	 if(amount<=0) {
		 throw new IllegalArgumentException("Amount must be positive");
	 }
	 
	 
	 if(amount>balance) {
		 throw new IllegalArgumentException("Insufficient balance");
	 }
	 balance-=amount;
	 
 }


public String getAccountNumber() {
	return AccountNumber;
}



public double getBalance() {
	return balance;
}






 
 
 
 
 
}

