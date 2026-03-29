  abstract class Shape {

    abstract void calculateArea(); // abstrct method

}
class Circle extends Shape {
          double radius ;

          Circle(double radius){
            this.radius = radius;
          }
    void calculateArea(){
        double area = 3.14 * radius * radius ;
        System.out.println("Area of circle is :" + area);  
      }
}
public class BasicAbstraction{
  public static void main(String args[]){

    
    Circle c = new Circle(5);
    c.calculateArea();

  }
}