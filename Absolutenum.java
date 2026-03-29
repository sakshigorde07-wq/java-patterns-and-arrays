import java.util.Scanner;
public class Absolutenum
{
  public static void main(String args[])
     {
       Scanner sc = new Scanner(System.in);
        
       System.out.println("Enter the number: ");
       int num = sc.nextInt();
  
       if(num<0)
          {
            num = -1 * num ;
          }
       System.out.println("Absolute Value: "+num);
       sc.close();
     }
}