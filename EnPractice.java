package OOPS;
class Employee {
	//private variable (data hiding)
	 private String name;
	 private int marks;
	 
	 //setter for name
	 public void setName(String name){
		 this.name= name;
		 }
	 // validation added
	 public void setMarks(int marks) {
		if(marks>=0 && marks<=100){
			this.marks = marks;
		}
		else {
			System.out.println("invalid marks!");
			
		}
	 }
	 public String getName() {
		 return name;
	 }
	 public int getMarks() {
		 return marks;
	 }	 
}
public class EnPractice{
	public static void main(String args[]) {
		
		Employee e = new Employee();
		
		e.setName("Sakshi");
		e.setMarks(50);
		
		System.out.println("Name:" +e.getName());
		System.out.println("Marks:" +e.getMarks());
		
	}
}

	 
	 
	 
	


