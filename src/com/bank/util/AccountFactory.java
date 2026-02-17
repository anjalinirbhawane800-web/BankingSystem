package com.bank.util;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.FixedDepositAccount;
import com.bank.model.SavingAccount;

public class AccountFactory {
public static Account 
createAccount(String type, String accNo, String holdername, double bal) {
	switch(type.toUpperCase()) {
	case "SAVINGS" : return new SavingAccount(accNo, holdername, bal);
			
	case "CURRENT" : return new CurrentAccount(accNo, holdername, bal);
	
	case "FD" : return new FixedDepositAccount(accNo, holdername, bal);
	
	default : throw new IllegalArgumentException("Invalid Account Type");
	
}
}
}