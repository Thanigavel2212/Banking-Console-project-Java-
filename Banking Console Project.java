
//Account class:

package BankingConsoleApp;


public class Account<pubilc> {
	
	private String accountNumber;
	private String holderName;
	private double balance;
	
	Account(String accountNumber,String holderName) {
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.balance = 0.0;
		 
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public String getholderName() {
		return holderName;
		
	}
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance += amount;
			System.out.println("Deposited: "+amount);
		}
		else {
			System.out.println("Invalid deposit amount.");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount <= balance) {
			balance -= amount;
			System.out.println("Withdraw: "+amount);
		}
		else {
			System.out.println("Invalid or Insufficient funds");
		}
	}
	

}
========================
//Bank class:

package BankingConsoleApp;

import java.util.HashMap;

public class Bank {
	
	private HashMap<String,Account> accounts = new HashMap<>();
	
	public void createaccount(String accountnumber,String holderName) {
		if(accounts.containsKey(accountnumber)) {
			System.out.println("Account already exists.");
			
		}
		else {
			accounts.put(accountnumber, new Account(accountnumber,holderName));
			 
		}
	}
	public Account getAccount(String accountNumber)
	{
		return accounts.get(accountNumber);
		
	}
}
===========================
//Main class:

package BankingConsoleApp;

import java.util.*;

public class MainBankClass {

	public static void main(String[] args) {
		 
		Scanner scan = new Scanner(System.in);
		Bank bank = new Bank();
		boolean exit = false;
		
		while(!exit) {
			System.out.println("------Bank Menu------");
			System.out.println("Create Account");
			System.out.println("Deposit");
			System.out.println("Withdraw");
			System.out.println("Check Balance");
			System.out.println("Exit");
			System.out.println("Enter Choice");
			
			int choice = scan.nextInt();
			scan.nextLine();  
			
			switch(choice) {
			case 1:
			    System.out.print("Enter Account Number: ");
			    String accNum = scan.nextLine();

			    System.out.print("Enter Holder Name: ");
			    String holderName = scan.nextLine();

			    System.out.print("Confirm account creation? (yes/no): ");
			    String confirm = scan.nextLine();

			    if (confirm.equalsIgnoreCase("yes")) {
			        System.out.print("Creating account");
			        try {
			            for (int i = 0; i < 3; i++) {
			                Thread.sleep(700); // 0.7 second delay
			                System.out.print(".");
			            }
			        } catch (InterruptedException e) {
			            e.printStackTrace();
			        }
			        System.out.println("\nAccount created successfully!");
			        bank.createaccount(accNum, holderName);
			    } else {
			        System.out.println("Account creation cancelled.");
			    }
			    break;



				
			case 2:
				System.out.println("Enter Account Number");
				accNum = scan.nextLine();
				Account accDeposit = bank.getAccount(accNum);
				
				if(accDeposit != null) {
					System.out.println("Enter Amount to Deposit");
					double depositAmount =scan.nextDouble();
					accDeposit.deposit(depositAmount);
				}
				else {
					System.out.println("Account not found");
				}
				break;
			
			case 3:
				
				System.out.println("Enter Account Number");
				accNum = scan.nextLine();
				Account accWithdraw = bank.getAccount(accNum);
				
				if (accWithdraw != null) {
					System.out.println("Enter Amount to Withdraw");
					double withdrawAmount = scan.nextDouble();
					accWithdraw.withdraw(withdrawAmount);
				}
				else {
					System.out.println("Account Not Found");
					
				}
				break;
			
			case 4:
				System.out.println("Enter Amount Number: ");
				accNum = scan.nextLine();
				Account accBalance =bank.getAccount(accNum);
				
				if(accBalance !=null) {
					System.out.println("Account holder: "+ accBalance.getholderName());
					System.out.println("Balance: "+accBalance.getBalance());
				}
				else {
					System.out.println("Amount not found");
					break;
					
				}
			case 5	:
				exit =true;
				System.out.println("Exiting...Thank You!");
				break;
				
				default:
					System.out.println("invlid choice. try again");
				
			
			
			}
			
			
			
		}
		
	}

}
