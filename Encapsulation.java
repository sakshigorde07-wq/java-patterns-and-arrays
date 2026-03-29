package OOPS;
class BankAccount{
	private int balance;
	
	public void deposit(int amount){
		 balance += amount;
	}
		 
    public void withdraw(int amount){
    	balance -= amount;
    }
    public int getbalance(){
    	return balance;
    }
    
    
    
}
public class Encapsulation{
	public static void main(String args[]) {
		
		BankAccount acc = new BankAccount();
		acc.deposit(50000);
		acc.withdraw(1000);
		
		System.out.println("Balance:" +acc.getbalance());
	}
}
	

