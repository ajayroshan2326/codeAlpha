import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private List<Room> rooms;
    private List<Reservation> reservations;

    private final String ROOMS_FILE = "data/rooms.txt";
    private final String RES_FILE = "data/reservations.txt";

    public Hotel() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
        loadRooms();
        loadReservations();
    }

    private void loadRooms() {
        try (BufferedReader br = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                rooms.add(new Room(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2]),
                        Boolean.parseBoolean(data[3])
                ));
            }
        } catch (IOException e) {
            System.out.println("No rooms file found. Creating sample rooms...");
            createSampleRooms();
            saveRooms();
        }
    }

    private void saveRooms() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ROOMS_FILE))) {
            for (Room r : rooms) {
                bw.write(r.getRoomNumber() + "," + r.getCategory() + "," + r.getPricePerNight() + "," + r.isAvailable());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadReservations() {
        try (BufferedReader br = new BufferedReader(new FileReader(RES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                reservations.add(new Reservation(
                        data[0],
                        Integer.parseInt(data[1]),
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3])
                ));
            }
        } catch (IOException e) {
            System.out.println("No reservations file found.");
        }
    }

    private void saveReservations() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RES_FILE))) {
            for (Reservation r : reservations) {
                bw.write(r.getCustomerName() + "," + r.getRoomNumber() + "," + r.getNights() + "," + r.getTotalCost());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void createSampleRooms() {
        rooms.add(new Room(101, "Standard", 1000, true));
        rooms.add(new Room(102, "Standard", 1000, true));
        rooms.add(new Room(201, "Deluxe", 2000, true));
        rooms.add(new Room(202, "Deluxe", 2000, true));
        rooms.add(new Room(301, "Suite", 3000, true));
    }

    public void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
            }
        }
    }

    public boolean bookRoom(String customerName, int roomNumber, int nights) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && r.isAvailable()) {
                r.setAvailable(false);
                double totalCost = r.getPricePerNight() * nights;
                reservations.add(new Reservation(customerName, roomNumber, nights, totalCost));
                saveRooms();
                saveReservations();
                return true;
            }
        }
        return false;
    }

    public boolean cancelReservation(String customerName, int roomNumber) {
        Reservation found = null;
        for (Reservation res : reservations) {
            if (res.getCustomerName().equalsIgnoreCase(customerName) && res.getRoomNumber() == roomNumber) {
                found = res;
                break;
            }
        }
        if (found != null) {
            reservations.remove(found);
            for (Room r : rooms) {
                if (r.getRoomNumber() == roomNumber) {
                    r.setAvailable(true);
                    break;
                }
            }
            saveRooms();
            saveReservations();
            return true;
        }
        return false;
    }

    public void showAllReservations() {
        System.out.println("\nAll Reservations:");
        for (Reservation res : reservations) {
            System.out.println(res);
        }
    }

    public double getRoomPrice(int roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                return r.getPricePerNight();
            }
        }
        return 0;
    }
}
