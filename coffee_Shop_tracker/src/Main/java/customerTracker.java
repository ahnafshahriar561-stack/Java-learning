package Main.java;

public class customerTracker {
    String customerName;
    String drinkName;
    int    quantity;
    double productPrice;
    double total_cost = 0;

    public static int totalOrdersCreated = 0;
    public static double totalRevenue = 0 ;
    protected customerTracker(String customerName,String drinkName,int quantity){
        this.customerName = customerName;
        this.drinkName = drinkName;
        this.quantity= quantity;
        totalOrdersCreated++;
        if(drinkName.equalsIgnoreCase("latte")){
            this.productPrice = 2.5;
        }
        else if(drinkName.equalsIgnoreCase("cappachino")){
            this.productPrice = 7.5;
        }
        else{
            this.productPrice = 3.5;

        }

        total_cost = productPrice*quantity;
    }
    protected customerTracker(String customerName,String drinkName) {
        this.customerName = customerName;
        this.drinkName = drinkName;
        this.quantity= 1 ;
        totalOrdersCreated++;
        if(drinkName.equalsIgnoreCase("latte")){
            this.productPrice = 2.5;
        }
        else if(drinkName.equalsIgnoreCase("cappachino")){
            this.productPrice = 7.5;
        }
        else{
            this.productPrice = 3.5;

        }
        total_cost = productPrice*quantity;
    }
    protected customerTracker(String customerName){
        this.customerName = customerName;
        this.drinkName = "Americano";
        this.quantity= 1 ;
        this.productPrice = 3.5;
        totalOrdersCreated++;
        total_cost = productPrice*quantity;
    }
    public void printRecipt(String customerName, String drinkName, int quantity,double productPrice ){
        System.out.println(" ths is " +this.customerName + "order of " + drinkName + "  " +" quantity : " + quantity );

        System.out.println("total cost is  = " + total_cost );
        totalRevenue += total_cost;
    }

    public void DailySummery(){

        System.out.println("today total number of orders are  :" +(totalOrdersCreated -1));
        System.out.println("total revenue earned   ="  + totalRevenue);
    }

}
