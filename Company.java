 abstract class Employees{

    abstract void calculateSalary();
    
 }
 class FullTimeEmployee extends Employees{

    double Salary ;

    FullTimeEmployee (double Salary){
        this.Salary =Salary;
    }

    void calculateSalary(){
        System.out.println("Salary:" + Salary);
    }
 }

public class Company {
    public static void main(String args[]){

        FullTimeEmployee ft = new FullTimeEmployee(45000);
        ft.calculateSalary();
    }
    
}
