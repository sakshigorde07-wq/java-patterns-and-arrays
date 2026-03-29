package OOPS;

 class Account {
	 private double balance;
	 
	 // constructor
	 public Account(double balance) {
		 
		 if(balance>=1000) {
			 this.balance = balance;
		 }
		 else {
			 System.out.println("minimum opening balance must be 1000.");
			 this.balance = 1000; // default set
		 }
	 }
	 //deposit method
	 public void deposit(double amount) {
		 
		 if(amount > 0) {
			 balance += amount;
			 System.out.println("Deposited:" +amount);
		 }
		 else {
			 System.out.println("cannot deposit negative or zero amount");	 
		 }
	 }
	 //withdraw method
	 public void withdraw(double amount) {
		 if(amount <= 0) {
			 System.out.println("Invalid withdrawal amount");
		 }
		 else if(balance - amount<1000) {
			 System.out.println("Cannot withdraw ! minimum balance must be 1000.");
		 }
		 else {
			 balance -= amount;
			 System.out.println("Withdrawn:" + amount);
		 }	 
	 }
	 //getter method
	 public double getBalance() {
		 return balance;
	 }
 }
	 public class BankSystem{
		 public static void main(String args[]) {
			 
			 Account acc = new Account(5000);
			 
			 acc.deposit(2000);
			 acc.deposit(-600);
			 
			 acc.withdraw(3000);
			 acc.withdraw(4000);
			 
			 System.out.println("Final Balance:" +acc.getBalance());
		 }
	 }
	 
