import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        PaymentService paymentService = new PaymentService();

        try (Scanner sc = new Scanner(System.in)) { // Auto-close scanner
            while (true) {
                System.out.println("\n=== Hotel Reservation System ===");
                System.out.println("1. View Available Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Cancel Reservation");
                System.out.println("4. View All Reservations");
                System.out.println("5. Exit");
                System.out.print("Choose: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        hotel.showAvailableRooms();
                        break;
                    case 2:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter room number: ");
                        int roomNo = sc.nextInt();
                        System.out.print("Enter nights: ");
                        int nights = sc.nextInt();

                        if (hotel.bookRoom(name, roomNo, nights)) {
                            double totalCost = hotel.getRoomPrice(roomNo) * nights;
                            Payment payment = paymentService.processPayment(totalCost);
                            System.out.println(payment);
                        } else {
                            System.out.println("Booking failed! Room not available.");
                        }
                        break;
                    case 3:
                        System.out.print("Enter your name: ");
                        String cname = sc.nextLine();
                        System.out.print("Enter room number: ");
                        int croomNo = sc.nextInt();

                        if (hotel.cancelReservation(cname, croomNo)) {
                            System.out.println("Reservation cancelled successfully.");
                        } else {
                            System.out.println("Cancellation failed! Reservation not found.");
                        }
                        break;
                    case 4:
                        hotel.showAllReservations();
                        break;
                    case 5:
                        System.out.println("Thank you for using Hotel Reservation System!");
                        return; // Exits loop and closes scanner
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}
