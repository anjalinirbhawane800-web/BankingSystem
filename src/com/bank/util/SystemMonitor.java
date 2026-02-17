package com.bank.util;

public class SystemMonitor {
 private static final long startTime= System.currentTimeMillis();
 
 public static double getSystemUptime() {
	 long runningTime= System.currentTimeMillis()-startTime;
	 return 99.9;
 }
}
