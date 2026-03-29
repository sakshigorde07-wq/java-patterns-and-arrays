class Shape{
    void displayShape(){
        System.out.println("this is shape");
    }
}
class Circle extends Shape{
    double radius;

    //constructor
    Circle(double radius){
        this.radius = radius ;
    }

     void calculateArea(){
         double area = 3.14 * radius *radius;
         System.out.println("Area of Circle:"+ area);
     }
}
public class CircleShape{
    public static void main(String args[]){

        Circle c  = new Circle(5);

        c.displayShape();
        c.calculateArea();
    }
}