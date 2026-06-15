package cab;

  public class CabService {

	  public double calculateBaseFare(Cab cab) {
        return cab.getDistance() * cab.getFareperkm();
    }

	  public double calculateDiscount(double baseFare, double discountPercentage) {
        return (baseFare * discountPercentage) / 100;
    }

	  public double calculateTotalFare(Cab cab) {
        double baseFare = calculateBaseFare(cab);
        double discount = calculateDiscount(baseFare, cab.getDiscountpercentage());

        return baseFare + cab.getExtracharges() - discount;
    }

   public void printTripSummary(Cab cab) {
        double baseFare = calculateBaseFare(cab);
        double discount = calculateDiscount(baseFare, cab.getDiscountpercentage());
        double totalFare = calculateTotalFare(cab);

        System.out.println(" TRIP SUMMARY ");
        System.out.println("Distance: " + cab.getDistance() + " km");
        System.out.println("Fare per km: ₹" + cab.getFareperkm());
        System.out.println("Base Fare: ₹" + baseFare);
        System.out.println("Extra Charges: ₹" + cab.getExtracharges());
        System.out.println("Discount Applied: ₹" + discount);
        System.out.println("Total Payable Fare: ₹" + totalFare);
        System.out.println("------------------------");
    }
}
