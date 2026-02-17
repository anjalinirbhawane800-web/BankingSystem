package com.bank.model;

public class CurrentAccount extends Account{

	public CurrentAccount(String accNo, String holdername, double bal) {
		super(accNo, holdername, bal);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double CalculateIntrest() {
		// TODO Auto-generated method stub
		return  balance*0.005 ;
	}

}
