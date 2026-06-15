package cab;

public class Cab {
	
	private double distance;
	private double fareperkm;
	private double extracharges;
	private double discountpercentage;
	
	public Cab(double distance,double fareperkm, double extracharges, double discountpercentage) {
		this.distance = distance;
		this.fareperkm = fareperkm;
		this.extracharges = extracharges;
		this.discountpercentage = discountpercentage;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}

	public double getFareperkm() {
		return fareperkm;
	}

	public void setFareperkm(double fareperkm) {
		this.fareperkm = fareperkm;
	}

	public double getExtracharges() {
		return extracharges;
	}

	public void setExtracharges(double extracharges) {
		this.extracharges = extracharges;
	}

	public double getDiscountpercentage() {
		return discountpercentage;
	}

	public void setDiscountpercentage(double discountpercentage) {
		this.discountpercentage = discountpercentage;
	}
	
	
}
