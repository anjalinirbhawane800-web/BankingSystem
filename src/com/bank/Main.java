package com.bank;

import com.bank.model.Account;
import com.bank.services.BankingService;
import com.bank.util.AccountFactory;
import com.bank.util.DashboardPrinter;
import com.bank.util.LoggerUtil;

public class Main {
public static void main(String[] args) {
	LoggerUtil.log("INFO ",  "Test log message");
	BankingService service= new BankingService();
	Account a1= AccountFactory.createAccount("SAVINGS","ACC-1001","Riya Roy" ,150000);
	Account a2= AccountFactory.createAccount("CURRENT","ACC-2045","Anika Mahajan",520500);
	Account a3= AccountFactory.createAccount("FD","Acc-205","Nandini Kumar", 50000);
	
	service.addAccount(a1);
	service.addAccount(a2);
	service.addAccount(a3);
	
	
	System.out.println();
	DashboardPrinter.printDashboard(service);

	System.out.println();
	
	System.out.println("HIGH VALUE ACCOUNTS (>1000,000)");
service.getHightValueAccounts().forEach(acc->System.out.println(acc.getAccountNumber()+  "  "+"₹"+ " " + acc.getBalance()));

}
}
