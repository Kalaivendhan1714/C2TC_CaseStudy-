package com.tnsif.bank;

import java.util.List;
import java.util.Scanner;

public class BankingSystemApp {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        BankingService service = new BankingServiceImpl();
	        int choice;

	        do {
	            System.out.println("\n===== BANKING SYSTEM =====");
	            System.out.println("1. Add Customer");
	            System.out.println("2. Add Account");
	            System.out.println("3. Add Beneficiary");
	            System.out.println("4. Add Transaction");
	            System.out.println("5. Find Customer");
	            System.out.println("6. List Accounts");
	            System.out.println("7. List Transactions");
	            System.out.println("8. List Beneficiaries");
	            System.out.println("9. Exit");
	            System.out.print("Enter choice: ");

	            choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    System.out.print("Customer ID: ");
	                    int cid = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Address: ");
	                    String address = sc.nextLine();
	                    System.out.print("Contact: ");
	                    String contact = sc.nextLine();
	                    service.addCustomer(new Customer(cid, name, address, contact));
	                    System.out.println("Customer added!");
	                    break;

	                case 2:
	                    System.out.print("Account ID: ");
	                    int aid = sc.nextInt();
	                    System.out.print("Customer ID: ");
	                    int cuid = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Account Type: ");
	                    String type = sc.nextLine();
	                    System.out.print("Balance: ");
	                    double balance = sc.nextDouble();
	                    service.addAccount(new Account(aid, cuid, type, balance));
	                    System.out.println("Account created!");
	                    break;

	                case 3:
	                    System.out.print("Beneficiary ID: ");
	                    int bid = sc.nextInt();
	                    System.out.print("Customer ID: ");
	                    int bcid = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Name: ");
	                    String bname = sc.nextLine();
	                    System.out.print("Account No: ");
	                    String accNo = sc.nextLine();
	                    System.out.print("Bank: ");
	                    String bank = sc.nextLine();
	                    service.addBeneficiary(
	                        new Beneficiary(bid, bcid, bname, accNo, bank)
	                    );
	                    System.out.println("Beneficiary added!");
	                    break;

	                case 4:
	                    System.out.print("Account ID: ");
	                    int taid = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Type (Deposit/Withdrawal): ");
	                    String ttype = sc.nextLine();
	                    System.out.print("Amount: ");
	                    double amount = sc.nextDouble();
	                    service.addTransaction(new Transaction(taid, ttype, amount));
	                    break;

	                case 5:
	                    System.out.print("Customer ID: ");
	                    int fcid = sc.nextInt();
	                    Customer c = service.findCustomerById(fcid);
	                    if (c != null)
	                        System.out.println(c);
	                    else
	                        System.out.println("❌ Customer not found!");
	                    break;

	                case 6:
	                    System.out.print("Customer ID: ");
	                    int lc = sc.nextInt();
	                    List<Account> accs = service.getAccountsByCustomerId(lc);
	                    accs.forEach(System.out::println);
	                    break;

	                case 7:
	                    System.out.print("Account ID: ");
	                    int la = sc.nextInt();
	                    List<Transaction> txs = service.getTransactionsByAccountId(la);
	                    txs.forEach(System.out::println);
	                    break;

	                case 8:
	                    System.out.print("Customer ID: ");
	                    int bc = sc.nextInt();
	                    List<Beneficiary> bens = service.getBeneficiariesByCustomerId(bc);
	                    bens.forEach(System.out::println);
	                    break;

	                case 9:
	                    System.out.println("Thank you! Exiting...");
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }

	        } while (choice != 9);

	        sc.close();
	    }
	}

   