class FoodOrder{
  private  double price;

   public FoodOrder(double price){
    this.price = price ;
  }
  public double getprice(){
    return price;
  }

   public void calculatePrice(){
    System.out.println("Calculating food  price....");
  }
}

class PizzaOrder extends FoodOrder {

    private double cheeseCost;

    public PizzaOrder(double price , double cheeseCost){
        super(price);
        this.cheeseCost = cheeseCost;

    }
    public void calculatePrice(){
        double total = getprice() + cheeseCost;
        System.out.println("Pizza Total Price:" + total);
    }
}


class BurgerOrder extends FoodOrder{
    private double pattyCost;

    public BurgerOrder(double price , double pattyCost){
    super(price);
    this.pattyCost = pattyCost;
}
public void calculatePrice(){
    double total = getprice() + pattyCost ;
    System.out.println("Burger Total Price:" + total);
}
}

class PastaOrder extends FoodOrder{
    private double sauceCost;

    public PastaOrder(double price , double sauceCost){
        super(price);
        this.sauceCost = sauceCost;
    }
    public void calculatePrice(){
        double total = getprice() + sauceCost ;
        System.out.println("Pasta Total Price:" + total);    
    }

}

public class FoodDeliveryApp {
    public static void main(String args[]){

        FoodOrder order;

        order = new PizzaOrder(400, 39);
        order.calculatePrice();

        order = new BurgerOrder(300 ,29);
        order.calculatePrice();

        order = new PastaOrder(200 , 59);
        order.calculatePrice();
        }
    
}
