package com.bank.util;

import com.bank.services.BankingService;

public class DashboardPrinter {
public static void printDashboard(BankingService service) {
	
	System.out.println("=================================================================");
	
	System.out.println("JAVA BANKING SYSTEM SIMULATION");
	
	System.out.println("=================================================================");

	
	System.out.println("SYSTEM OVERVIEW :");
	System.out.println(" * Total Accounts :"+ "  "+ service.getTotalAccounts());
	System.out.println(" * Total Balance : "+ "  "+service.getTotalBalance());
	System.out.println(" * Active Transaction Today: " +"  "+service.getActiveTransactionsToday());
	System.out.println(" * System Uptime : "+"  "+SystemMonitor.getSystemUptime()+ "%\n");
	
	
	
	
	long savings=service.countSavingAccounts();
	long current= service.countCurrentAccounts();
	long fd= service.coundFDAccounts();
	
	System.out.println("ACCOUNT MANAGEMENTS:");
	System.out.println("Saving Accounts : "+ " "+ savings+ "(" + Math.round(service.calculatePercentage(savings))+ "%)");
	System.out.println("Current Accounts : " + " "+ current + "(" + Math.round(service.calculatePercentage(current))+ "%)");
	System.out.println(" Fixed Deposit : "+ " "+ fd+ "(" + Math.round(service.calculatePercentage(fd))+ "%)");


System.out.println("INTREST CALCULATION:");
System.out.println(" * Saving Accounts : 4.0% p.a");
System.out.println(" * Current Accounts : 0.005% p.a");
System.out.println(" * Fixed Deposit Account: 0.065% p.a");
System.out.println(" * Total Intrest Monthly : ₹"+ Math.round(service.getTotalMonthlyIntrest()));










}

}
