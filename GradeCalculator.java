package OOPS;
class Teachers{
	//private variables
	private String name;
	private int marks;
	private  String subject;
	
	// constructor 
	public Teachers(String name , int marks , String subject){
		//prevent emplty name
		if(name == null || name.trim().isEmpty()) {
			System.out.println("Name cannot be empty!");
			this.name = "Unknown";
		}
		else {
			this.name = name;
		}
		
		this.subject = subject;

		this.marks = marks;
		
		//reuse validation
		//setMarks(marks);
	}
		
		//setter method 
		public void setMarks(int marks) {
		    if (marks >= 0 && marks <= 100) {
		        this.marks = marks;
		    } else {
		        System.out.println("Invalid Marks! Setting to 0.");
		        this.marks = 0;
		    }		
	}
		//Getter method
		public String getName() {
			return name;
	}
		public int getMarks() {
			return marks;
		}
		public String getSubject() {
			return subject;
		}
		
	// grade calculation method
		public String calculaterGrade(){
			if(marks>=90)
				return "A";
			else if(marks>=75)
				return "B";
			else if(marks>=50)
				return "C";
			else
				return "Fail";
			
		}
		
		//pass /fail method
		public boolean isPass() {
			return marks>=50;
			
		}		
}
public class GradeCalculator{
	public static void main(String args[]) {
		
		Teachers t1 = new Teachers("Sakshi", 88, "Math");
		Teachers t2 = new Teachers("Samyukta" , 79, "English");
		Teachers t3 = new Teachers("Aarohi" , 98 , "Hindi");	
		
		// store in array
		Teachers [] Teachers = {t1 , t2 , t3};
		
		int total = 0;
		
		Teachers topper = Teachers[0];
		
		System.out.println("----Teachers Details----");
		
		for(Teachers t : Teachers) {
			total += t.getMarks();
			
			// find topper
			if(t.getMarks() > topper.getMarks()) {
				topper = t;
			}
			System.out.println("Name:" +t.getName());
			System.out.println("Subject:" +t.getSubject());
			System.out.println("Marks:" +t.getMarks());
			System.out.println("Grade:" +t.calculaterGrade());
			System.out.println("Pass:" + t.isPass());
			System.out.println("--------------------");
			
		}
		System.out.println("Topper:" + topper.getName());
		
		// calculate average
		double average = (double) total/Teachers.length;
		System.out.println("Average Marks: " + average);
		
	}
}





