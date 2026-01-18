package com.tnsif.bank;
import java.time.LocalDateTime;
public class Transaction {
	   private int transactionID;
	    private int accountID;
	    private String type;
	    private double amount;
	    private LocalDateTime timestamp;

	    public Transaction(int accountID, String type, double amount) {
	        this.accountID = accountID;
	        this.type = type;
	        this.amount = amount;
	        this.timestamp = LocalDateTime.now();
	    }

	    public int getAccountID() {
	        return accountID;
	    }

	    public String getType() {
	        return type;
	    }

	    public double getAmount() {
	        return amount;
	    }

	    public void setTransactionID(int transactionID) {
	        this.transactionID = transactionID;
	    }

	    @Override
	    public String toString() {
	        return "Transaction ID: " + transactionID +
	               ", Type: " + type +
	               ", Amount: " + amount +
	               ", Time: " + timestamp;
	    }
	}
