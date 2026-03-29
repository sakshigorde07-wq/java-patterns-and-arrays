
class Vehicle{
	
	String brand;
	int speed;
	
	void displayInfo() {
		System.out.println("Brand: " + brand);
		System.out.println("Speed :" + speed);
	}
}

class Car extends Vehicle{
	String fuelType;
	
	void showCarInfo() {
		System.out.println("Fuel Type: " + fuelType);
		
	}
}
public class VehicleSystem {
	public static void main(String args[]) {
		
		Car c = new Car();
		
		c.brand= "BMW";
		c.speed = 40;
		c.fuelType = "CNG";
		
		c.displayInfo();
		c.showCarInfo();
	
	}

}
