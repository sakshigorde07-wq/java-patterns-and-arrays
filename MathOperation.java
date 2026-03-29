/*class Operation {
    
    int multiply(int a , int b){
        return a * b;
    }

    int multiply(int a , int b , int c){
        return a * b * c ;
    }

    double multiply(double a , double b){
        return a * b;
    }   
}

public class MathOperation{
    public static void main(String args[]){

        Operation o = new Operation();

        System.out.println(o.multiply(12,13,14));
        System.out.println(o.multiply(12,13));
        System.out.println(o.multiply(12.22 ,13.33));
    }
} */

    // Runtime polymorphism

    /*class Shape{
        void draw(){
            System.out.println("this is  shape");
        }
    }

        class Circle extends Shape{
             void draw(){
                System.out.println(" Drawing a  Circle");
             }
        }
        class Rectangle extends Shape{
              void draw(){
                System.out.println("Drawing a  Rectangle");
              }
        }
        class Triangle extends Shape{
            void draw(){
                System.out.println("Drawing a Triangle");
            }
        }

        public class MathOperation{
            public static void main(String args[]){

                Shape s;

                s = new Circle();
                s.draw();

                s = new Rectangle();
                s.draw();

                s = new Triangle();
                s.draw();
            }
        } */



class Employeeee{

     void calculateSalary(){
        System.out.println("Calculating the  Salary");
    }
}

class Manager extends Employeeee{

    void calculateSalary(){

        int baseSalary = 150000;
        int bonus = 50000;
        int total = baseSalary + bonus ;

         System.out.println("Manager Salary:" + total);
    }    
}

class Developer extends Employeeee{
    void calculateSalary(){

        int baseSalary = 40000;
        int bonus =  5000;
        int total = baseSalary + bonus ;

        System.out.println("Developers Salary:" + total);
    }
}

class Interns extends Employeeee{
    void calculateSalary(){

         int stipend = 15000;

        System.out.println("Interns Salary:" + stipend);
    }
}

public class MathOperation{
    public static void main(String args[]){

        Employeeee e ;

        e = new Developer();
        e.calculateSalary();

        e = new Manager();
        e.calculateSalary();

        e = new Interns();
        e.calculateSalary();
    }
}
   


//NOTE: METHOD OVERLOADING - 
//same method name
//different parameters
//same class



//NOTE: METHOD OVERRIDING - RUNTIME POLYMORPHISM
//(INHERITANCE):
//same method
//same parameters
//different class (parent-child)