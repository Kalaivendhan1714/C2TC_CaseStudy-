package com.tnsif.bank;
import java.util.*;

public class BankingServiceImpl implements BankingService {
	 private Map<Integer, Customer> customers = new HashMap<>();
	    private Map<Integer, Account> accounts = new HashMap<>();
	    private Map<Integer, Transaction> transactions = new HashMap<>();
	    private Map<Integer, Beneficiary> beneficiaries = new HashMap<>();

	    private int transactionCounter = 1;

	    @Override
	    public void addCustomer(Customer customer) {
	        customers.put(customer.getCustomerID(), customer);
	    }

	    @Override
	    public void addAccount(Account account) {
	        accounts.put(account.getAccountID(), account);
	    }

	    @Override
	    public void addBeneficiary(Beneficiary beneficiary) {
	        beneficiaries.put(beneficiary.hashCode(), beneficiary);
	    }

	    @Override
	    public void addTransaction(Transaction transaction) {
	        Account account = accounts.get(transaction.getAccountID());

	        if (account == null) {
	            System.out.println("❌ Account not found!");
	            return;
	        }

	        if (transaction.getType().equalsIgnoreCase("Deposit")) {
	            account.setBalance(account.getBalance() + transaction.getAmount());
	            transaction.setTransactionID(transactionCounter);
	            transactions.put(transactionCounter++, transaction);
	            System.out.println("✅ Deposit successful!");
	            System.out.println("Current Balance: " + account.getBalance());
	        }
	        else if (transaction.getType().equalsIgnoreCase("Withdrawal")) {
	            if (account.getBalance() >= transaction.getAmount()) {
	                account.setBalance(account.getBalance() - transaction.getAmount());
	                transaction.setTransactionID(transactionCounter);
	                transactions.put(transactionCounter++, transaction);
	                System.out.println("✅ Withdrawal successful!");
	                System.out.println("Current Balance: " + account.getBalance());
	            } else {
	                System.out.println("❌ Insufficient balance!");
	                System.out.println("Available Balance: " + account.getBalance());
	            }
	        }
	        else {
	            System.out.println("❌ Invalid transaction type!");
	        }
	    }

	    @Override
	    public Customer findCustomerById(int id) {
	        return customers.get(id);
	    }

	    @Override
	    public List<Account> getAccountsByCustomerId(int customerId) {
	        List<Account> list = new ArrayList<>();
	        for (Account a : accounts.values()) {
	            if (a.getCustomerID() == customerId) {
	                list.add(a);
	            }
	        }
	        return list;
	    }

	    @Override
	    public List<Transaction> getTransactionsByAccountId(int accountId) {
	        List<Transaction> list = new ArrayList<>();
	        for (Transaction t : transactions.values()) {
	            if (t.getAccountID() == accountId) {
	                list.add(t);
	            }
	        }
	        return list;
	    }

	    @Override
	    public List<Beneficiary> getBeneficiariesByCustomerId(int customerId) {
	        List<Beneficiary> list = new ArrayList<>();
	        for (Beneficiary b : beneficiaries.values()) {
	            if (b.getCustomerID() == customerId) {
	                list.add(b);
	            }
	        }
	        return list;
	    }

	    @Override
	    public Collection<Customer> getAllCustomers() {
	        return customers.values();
	    }
	}

