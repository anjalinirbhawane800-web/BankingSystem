package com.bank.service;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.FixedDepositAccount;
import com.bank.model.SavingAccount;
import com.bank.services.BankingService;
import com.bank.util.AccountFactory;

public class BankingServiceTest {
	private Account savings;
	private Account current;
	private Account fd;
	private BankingService bankingservice;
	
	
	
	@BeforeEach
	void setUp() {
		savings=new SavingAccount("Acc10001", "Shweta", 10000);
		current= new CurrentAccount("Acc10002", "Sumit", 20000);
		fd=new FixedDepositAccount("Acc10003", "Priya", 50000);
		bankingservice = new BankingService();
	
	}
	
	@Test
void testDeposit() {
	Account acc=new SavingAccount("ACC1001", " Anjali", 1000  );
	acc.deposit(500);
	
	assertEquals(1500, acc.getBalance());
}
	@Test
	void TestWithdraw() {
		Account acc= new SavingAccount("ACC1002", "Anjali",1000);
		acc.withdraw(400);
		
		assertEquals(600, acc.getBalance());
	}

	@Test
	void testWithdrawInsufficientBalance() {
		Account acc= new SavingAccount("ACC1003", "Anjali", 500);
		assertThrows(IllegalArgumentException.class,()->{
			acc.withdraw(12000);
		});
		
	}
	
	
	@Test 
	void testAccountFactory() {
		Account acc= AccountFactory.createAccount("SAVINGS", "ACC20001","Test User",100000);
		assertTrue(acc instanceof SavingAccount);
	}

	@Test
	void testSavingIntrest() {
		double intrest= savings.CalculateIntrest();
		assertEquals(400, intrest);
	}
	
	
	@Test
	void testCurrentIntrest() {
		double intrest=current.CalculateIntrest();
		assertEquals(100, intrest);
		}
	
	@Test
	void testFDIntrest() {
		double intrest= fd.CalculateIntrest();
		assertEquals(3250.0, intrest,0.01);
	}
	
	@Test
	void testNegativeDeposit() {
		assertThrows(IllegalArgumentException.class, ()->{
			savings.deposit(-100);
		});
	}
	@Test
	void testHighValueAccount() {
		assertTrue(fd.getBalance() >10000 || fd.getBalance()>40000);
	}



	}


