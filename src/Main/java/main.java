package Main.java;
import java.util.Scanner;


public class main {

    public static void main(String[] args) {
        int a ;
        Scanner scanner = new Scanner(System.in);
        String[] Menu = {"latte", "Cappachino", "Americano"};
        System.out.println("here is the menu for order ");
        for (String item : Menu) {

            System.out.println(item);

        }
        String drinkname = "Americano";
        int quantity = 1;
        do{
            System.out.println("do you like to order(1 for yes , 0 for no)");
            a = scanner.nextInt();
            scanner.nextLine();
            if( a ==0 ){
                break;
            }
            boolean specificCoffee = false;
            boolean coffeeQuantity = false;
            System.out.println("Enter your Name ");
            String name = scanner.nextLine();
            System.out.println("do you want a specific coffee(0 for no, 1 for yes)");

            int b = scanner.nextInt();
            scanner.nextLine();
            if( b == 1){
                System.out.println("enter your specific coffee");
                drinkname = scanner.nextLine();

                specificCoffee = true;

            }
            System.out.println("do you want a specific quantity of coffee(0 for no, 1 for yes)");
            int c = scanner.nextInt();
            if( c == 1){
                System.out.println("Enter the quantity ");
                quantity = scanner.nextInt();
                coffeeQuantity = true ;

            }
            if(( specificCoffee == false) &&
            ( coffeeQuantity == false) ){
                customerTracker customer1 = new customerTracker(name);
                customer1.printRecipt(name, customer1.drinkName, customer1.quantity, customer1.productPrice);

            } else if (( specificCoffee == true) &&
                    ( coffeeQuantity == false)) {
                customerTracker customer1 = new customerTracker(name, drinkname);
                customer1.printRecipt(name, customer1.drinkName, customer1.quantity, customer1.productPrice);

            }
            else{
                customerTracker customer1 = new customerTracker(name, drinkname,quantity);
                customer1.printRecipt(name, customer1.drinkName, customer1.quantity, customer1.productPrice);
            }
        }while (a != 0 );

        System.out.println("days closing");
        customerTracker customer1 = new customerTracker("closed");
        customer1.DailySummery();

    }
}

