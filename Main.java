package cab;
import java.util.*;

public class Main {
	public static void main(String []args) {	
	    Scanner sc = new Scanner(System.in);
        CabService service = new CabService();

  boolean reset = true;

       while (reset) {

           System.out.println("CAB FARE CALCULATOR");

           System.out.print("Enter Distance (km): ");
            double distance = sc.nextDouble();

            System.out.print("Enter Fare per km: ");
            double farePerKm = sc.nextDouble();

            System.out.print("Enter Extra Charges: ");
            double extraCharges = sc.nextDouble();

            System.out.print("Enter Discount Percentage: ");
            double discountPercent = sc.nextDouble();

         
     Cab cab = new Cab(distance, farePerKm, extraCharges, discountPercent);

      	service.printTripSummary(cab);

            System.out.print("\nDo you want to reset and calculate again? (yes/no): ");
            sc.nextLine(); 
            String choice = sc.nextLine();

            if (!choice.equalsIgnoreCase("yes")) {
                reset = false;
            }
        }

        System.out.println("Thank you for using Cab Fare Calculator!");
        sc.close();
	}
}
