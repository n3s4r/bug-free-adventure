import customer_Database.Customer;

public class FootballTurf extends Turf {
	private double slotPrice;
	private boolean available;
	private String timeSlot;

	public FootballTurf(double slotPrice, boolean available) {
		this.slotPrice = slotPrice;
		this.available = available;
	}

	public void setSlotPrice(double slotPrice) {
		this.slotPrice = slotPrice;
	}

	public double getSlotPrice() {
		return slotPrice;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setTimeSlot(String timeSlot) {
		this.timeSlot = timeSlot;
	}

	public String getTimeSlot() {
		return timeSlot;
	}

	public double turfCost() {
		// No customer context available, so no discount applied.
		return slotPrice;
	}

	public double turfCost(Customer customer) {
		return slotPrice - applyDiscount(customer);
	}

	@Override
	public double applyDiscount() {
		// No customer context available — returns 0 by default.
		// Use applyDiscount(Customer) when loyaltyPoints-based discount is needed.
		return 0.0;
	}

	public double applyDiscount(Customer customer) {
		int points = customer.getloyaltyPoints();
		double discountRate;

		if (points >= 15) {
			discountRate = 0.15;
		} else if (points >= 10) {
			discountRate = 0.10;
		} else if (points >= 5) {
			discountRate = 0.05;
		} else {
			discountRate = 0.0;
		}

		return slotPrice * discountRate;
	}

	@Override
	public String toString() {
		return "FootballTurf{slotPrice=" + slotPrice + ", available=" + available + ", timeSlot=" + timeSlot + "}";
	}
}
