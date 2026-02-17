package com.bank.model;

public class SavingAccount extends Account{

	public SavingAccount(String accNo, String holdername, double bal) {
		super(accNo, holdername, bal);
		
	}

	@Override
	public double CalculateIntrest() {
		
		return balance*0.04;
	}

}
