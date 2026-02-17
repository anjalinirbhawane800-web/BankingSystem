package com.bank.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.FixedDepositAccount;
import com.bank.model.SavingAccount;
import com.bank.model.Transaction;
import com.bank.util.LoggerUtil;

public class BankingService {

	
	
	private Map<String, Account>accounts=new HashMap<>();
	public void addAccount(Account account) {
		accounts.put(account.getAccountNumber(), account);
	}
	
	public Optional<Account> getAccount(String accNo){
		return Optional.ofNullable(accounts.get(accNo));
		
	}
	
	public List<Account>getHightValueAccounts(){
		return accounts.values().stream().filter(acc->acc.getBalance()>100000).toList();
		
	}

	public int getTotalAccounts() {
		return accounts.size();
	}
	
	public double getTotalBalance() {
		return accounts.values().stream().mapToDouble(Account::getBalance).sum();
		
	}
	//private List<Transaction> transactions1=new ArrayList<>();
	
	private List<Transaction> transactions=new ArrayList<>();
	public void addTransaction(Transaction txt) {
		transactions.add(txt);
	}
	
	public long getActiveTransactionsToday() {
		LocalDate today= LocalDate.now();
		
		return transactions.stream().filter(tx-> tx.getTimestamp().toLocalDate().equals(today)).count();
	}
	
	public long countSavingAccounts() {
		return accounts.values().stream().filter(acc->acc instanceof SavingAccount).count();
	}
	
	public long countCurrentAccounts() {
		return accounts.values().stream().filter(acc-> acc instanceof CurrentAccount).count();
	}
	
	
	public long coundFDAccounts() {
		return accounts.values().stream().filter(acc-> acc instanceof FixedDepositAccount).count();
	}
	
	public  double calculatePercentage(long count) {
	return(count*100.0)/getTotalAccounts();
	}
	
	
	public double getTotalMonthlyIntrest() {
		return accounts.values().stream().mapToDouble(acc-> acc.CalculateIntrest()/12).sum();
	}

	
	public void deposit(String accNo, double amount) {
	
	LoggerUtil.log("INFO","Account created:" );
	LoggerUtil.log("INFO", "Deposit Succesful");
	LoggerUtil.log("Error", "Insufficemt Balance");
	
	}
	
}
