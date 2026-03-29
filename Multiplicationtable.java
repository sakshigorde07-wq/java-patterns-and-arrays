import java.util.Scanner;
public class Multiplicationtable{
    public static int printTable(int n){
        for(int i = 1; i<=10; i++){
            System.out.println(n*i);
        }
        return 0 ;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
    
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        printTable(num);

        sc.close();
    }
}