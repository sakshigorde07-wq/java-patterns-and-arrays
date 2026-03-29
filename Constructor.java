package OOPS;

 class Laptop {
	String brand;
	int ram;
	
	 Laptop(String b ,int r){
		 brand = b;
		 ram = r;
	 }
	 
void displayInfo() {
	System.out.println("Brand:" + brand);
	System.out.println("Ram:" + ram);
	
}
 }
public class Constructor{
	public static void main(String args[]){
		Laptop l1 = new Laptop("HP" , 8);
		Laptop l2 = new Laptop("Dell" ,16);
		
		l1.displayInfo();
		l2.displayInfo();
		
	}
}



