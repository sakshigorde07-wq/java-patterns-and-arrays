

class Boss {
	
	String name;
	double salary ;
	int id ;
	
	Boss(String name , int id , double salary){
	this.name = name;
	this.salary = salary;
	this.id = id;
	
	}
	
	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Salary:" + salary);
		System.out.println("ID: " + id);
		
	}	
}
class Developer extends Boss{
	double bonus;
	
	Developer(String name , int id , double salary , double bonus){
		super(name ,id, salary);
		this.bonus = bonus;
	}
	
	void displayDetails() {
		super.displayDetails();
		System.out.println("Bonus: " + bonus);
		System.out.println("Total Salary: "+ (salary + bonus));
		System.out.println("----------------");
		
	}
}
class Manager extends Boss{
	double allowance;
	
	Manager(String name , int id , double salary, double allowance){
		super(name,id,salary);
		this.allowance= allowance;
	}
	
	void displayDetails() {
     super.displayDetails();
   
	System.out.println("Allowance:" + allowance);
	System.out.println("Total Salary: " + (salary + allowance));
	System.out.println("-------------");
	}
}

public class CompanyManagement {
	public static void main(String args[]) {
	
		Developer d = new Developer("sakshi" , 74999 , 10000 ,2300);
		
		Manager m = new Manager("Krunal" , 6789 , 12334, 3455);
	
		d.displayDetails();
		m.displayDetails();
		
	
	}

}
