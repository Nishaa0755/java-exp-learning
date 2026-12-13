
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

// ================= ABSTRACT ROOM CLASS =================

abstract class Room {
    private final int roomNumber;
    private final double price;
    private final String type;

    public Room(int roomNumber, double price, String type) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.type = type;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public abstract void displayRoom();

    public abstract double calculatePrice(int days);
}

// ================= SINGLE ROOM =================

class SingleRoom extends Room {

    public SingleRoom(int number) {
        super(number, 1000, "Single");
    }

    @Override
    public void displayRoom() {
        System.out.println("Room " + getRoomNumber()
                + " | Single | Rs." + getPrice() + "/day");
    }

    @Override
    public double calculatePrice(int days) {
        return getPrice() * days;
    }
}

// ================= DOUBLE ROOM =================

class DoubleRoom extends Room {

    public DoubleRoom(int number) {
        super(number, 2000, "Double");
    }

    @Override
    public void displayRoom() {
        System.out.println("Room " + getRoomNumber()
                + " | Double | Rs." + getPrice() + "/day");
    }

    @Override
    public double calculatePrice(int days) {
        return getPrice() * days;
    }
}

// ================= DELUXE ROOM =================

class DeluxeRoom extends Room {

    public DeluxeRoom(int number) {
        super(number, 3500, "Deluxe");
    }

    @Override
    public void displayRoom() {
        System.out.println("Room " + getRoomNumber()
                + " | Deluxe | Rs." + getPrice() + "/day");
    }

    @Override
    public double calculatePrice(int days) {
        return getPrice() * days;
    }
}

// ================= CUSTOMER CLASS =================

class Customer {

    private final int customerId;
    private final String name;
    private final String phone;

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        System.out.println("Phone Number: " + phone);
    }
}

// ================= BOOKING CLASS =================

class Booking {

    private final int bookingId;
    private final Customer customer;
    private final Room room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    public Booking(int bookingId, Customer customer,
                   Room room, LocalDate checkIn,
                   LocalDate checkOut) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public double getBill() {
        int days = (int) ChronoUnit.DAYS.between(checkIn, checkOut);
        return room.calculatePrice(days);
    }

    public void displayBooking() {

        System.out.println("\n--------- BOOKING DETAILS ---------");

        System.out.println("Booking ID: " + bookingId);

        customer.displayCustomer();

        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getType());
        System.out.println("Check-in Date: " + checkIn);
        System.out.println("Check-out Date: " + checkOut);
        System.out.println("Total Days: "
                + ChronoUnit.DAYS.between(checkIn, checkOut));
        System.out.println("Total Bill: Rs." + getBill());

        System.out.println("-----------------------------------");
    }
}

// ================= MAIN HOTEL CLASS =================

public class HotelManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    static int customerCounter = 1;
    static int bookingCounter = 1001;

    // Initialize hotel rooms
    static void initializeRooms() {

        rooms.add(new SingleRoom(101));
        rooms.add(new SingleRoom(102));

        rooms.add(new DoubleRoom(201));
        rooms.add(new DoubleRoom(202));

        rooms.add(new DeluxeRoom(301));
        rooms.add(new DeluxeRoom(302));
    }

    // Check room availability
    static boolean isRoomAvailable(
            Room room, LocalDate checkIn, LocalDate checkOut) {

        for (Booking booking : bookings) {

            if (booking.getRoom().getRoomNumber()
                    == room.getRoomNumber()) {

                boolean overlap =
                        checkIn.isBefore(booking.getCheckOut())
                        && checkOut.isAfter(booking.getCheckIn());

                if (overlap) {
                    return false;
                }
            }
        }

        return true;
    }

    // Display all rooms
    static void showAllRooms() {

        System.out.println("\n========== ALL HOTEL ROOMS ==========");

        for (Room room : rooms) {
            room.displayRoom();
        }

        System.out.println("=====================================");
    }

    // Display available rooms
    static void displayAvailableRooms(
            LocalDate checkIn, LocalDate checkOut) {

        boolean found = false;

        System.out.println("\n========== AVAILABLE ROOMS ==========");

        for (Room room : rooms) {

            if (isRoomAvailable(room, checkIn, checkOut)) {

                room.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available for these dates.");
        }

        System.out.println("=====================================");
    }

    // Book a room
    static void bookRoom() {

        sc.nextLine();

        System.out.println("\n========== ROOM BOOKING ==========");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Name and phone cannot be empty!");
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            System.out.println("Enter a valid 10-digit phone number!");
            return;
        }

        LocalDate checkIn;
        LocalDate checkOut;

        try {

            System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
            checkIn = LocalDate.parse(sc.nextLine().trim());

            System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
            checkOut = LocalDate.parse(sc.nextLine().trim());

        } catch (Exception e) {

            System.out.println("Invalid date format!");
            return;
        }

        if (checkIn.isBefore(LocalDate.now())
                || !checkOut.isAfter(checkIn)) {

            System.out.println("Invalid booking dates!");
            return;
        }

        displayAvailableRooms(checkIn, checkOut);

        System.out.print("Enter Room Number: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid room number!");
            sc.nextLine();
            return;
        }

        int number = sc.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.getRoomNumber() == number) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {

            System.out.println("Room does not exist!");
            return;
        }

        if (!isRoomAvailable(selectedRoom, checkIn, checkOut)) {

            System.out.println("Sorry! This room is already booked.");
            return;
        }

        Customer customer = new Customer(
                customerCounter++, name, phone);

        Booking booking = new Booking(
                bookingCounter++,
                customer,
                selectedRoom,
                checkIn,
                checkOut
        );

        bookings.add(booking);

        System.out.println("\nRoom booked successfully!");

        booking.displayBooking();
    }

    // View all bookings
    static void viewBookings() {

        System.out.println("\n========== ALL BOOKINGS ==========");

        if (bookings.isEmpty()) {

            System.out.println("No bookings available.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    // Search booking
    static void searchBooking() {

        System.out.print("Enter Booking ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid booking ID!");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();

        for (Booking booking : bookings) {

            if (booking.getBookingId() == id) {

                booking.displayBooking();
                return;
            }
        }

        System.out.println("Booking not found!");
    }

    // Cancel booking
    static void cancelBooking() {

        System.out.print("Enter Booking ID to Cancel: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid booking ID!");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getBookingId() == id) {

                iterator.remove();

                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    // Main menu
    public static void main(String[] args) {

        initializeRooms();

        int choice = 0;

        do {

            System.out.println("\n======================================");
            System.out.println("      SMART HOTEL ROOM BOOKING");
            System.out.println("======================================");

            System.out.println("1. Display All Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Search Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {

                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

    case 1 ->
        showAllRooms();

    case 2 ->
        bookRoom();

    case 3 ->
        viewBookings();

    case 4 ->
        searchBooking();

    case 5 ->
        cancelBooking();

    case 6 ->
        System.out.println(
            "Thank you for using Smart Hotel Booking System!"
        );

    default ->
        System.out.println("Invalid choice! Try again.");
}

        } while (choice != 6);

        sc.close();
    }
}
