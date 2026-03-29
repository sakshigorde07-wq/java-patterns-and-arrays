package OOPS;

 class  BankingAccount {
	 private double balance;
	 
	 // constructor
	 private BankingAccount(double balance) {
		 this.balance = balance;
	 }
	 public static BankingAccount createAccount(double balance) {
		 if(balance < 1000) {
			 System.out.println("minimum balance must be 1000");
			 balance = 1000;
		 }
		 return new BankingAccount(balance);
	 }
	 public double getbalance() {
		 return balance;
		 
	 } 
 }
 public class StaticFactory{
	 public static void main(String args[]) {
		 BankingAccount acc = BankingAccount.createAccount(500);
		 
		 System.out.println("Balance:" + acc.getbalance());
	 }
 }
	