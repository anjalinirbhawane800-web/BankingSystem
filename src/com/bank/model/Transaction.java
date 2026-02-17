package com.bank.model;

import java.time.LocalDateTime;

public class Transaction {
private String type;
private double amount;
private LocalDateTime timeStamp;
public Transaction(String type, double amount, LocalDateTime timeStamp) {
	super();
	this.type = type;
	this.amount = amount;
	this.timeStamp = LocalDateTime.now();
}

public LocalDateTime getTimestamp() {
	return timeStamp;
}

}
