public class Reservation {
    private String customerName;
    private int roomNumber;
    private int nights;
    private double totalCost;

    public Reservation(String customerName, int roomNumber, int nights, double totalCost) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.nights = nights;
        this.totalCost = totalCost;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getNights() {
        return nights;
    }

    public double getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        return customerName + " | Room: " + roomNumber + " | Nights: " + nights + " | Total: $" + totalCost;
    }
}
