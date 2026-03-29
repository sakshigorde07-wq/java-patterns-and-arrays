 class Bank{
    double getIntrestRate(){
       return 0 ;
    }    
}

class SBI extends Bank{
     double getIntrestRate(){
        return 6.7 ;
    }
}
class HDFC extends Bank{
     double getIntrestRate(){
       
        return 7.8 ;
    }
}
class ICICI extends Bank{
     double getIntrest(){
        
        return 8.9 ;
    }
}

public class IntrestSystem{
    public static void main(String args[]){

    Bank b1 = new SBI(); 
    Bank b2 = new HDFC();
    Bank b3 = new ICICI();

        System.out.println(" SBI IntrestRate :" + b1.getIntrestRate() + "%");
        System.out.println(" HDFC IntrestRate:" + b2.getIntrestRate() + "%");
        System.out.println(" ICICI IntrestRate:" + b3.getIntrestRate() + "%");
}
}
