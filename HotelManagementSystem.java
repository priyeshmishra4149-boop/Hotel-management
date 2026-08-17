import java.util.ArrayList;
import java.util.Scanner;

class Customer {
    int id;
    String name;
    String phone;
    int roomNumber;
    int days;

    Customer(int id, String name, String phone, int roomNumber, int days) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.roomNumber = roomNumber;
        this.days = days;
    }

    void displayCustomer() {
        System.out.println("Customer ID   : " + id);
        System.out.println("Name          : " + name);
        System.out.println("Phone         : " + phone);
        System.out.println("Room Number   : " + roomNumber);
        System.out.println("Days Stayed   : " + days);
    }
}

class Room {
    int roomNumber;
    String type;
    double price;
    boolean available;

    Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.available = true;
    }

    void displayRoom() {
        System.out.println(
            "Room: " + roomNumber +
            " | Type: " + type +
            " | Price: ₹" + price +
            " | " + (available ? "Available" : "Booked")
        );
    }
}

public class HotelManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Room> rooms = new ArrayList<>();

    static int customerId = 1;

    public static void main(String[] args) {

    
        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Single", 1000));
        rooms.add(new Room(201, "Double", 1800));
        rooms.add(new Room(202, "Double", 1800));
        rooms.add(new Room(301, "Deluxe", 2500));

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     HOTEL MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Customers");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewCustomers();
                    break;

                case 4:
                    checkout();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    
    static void viewRooms() {

        System.out.println("\n--------- ROOM DETAILS ---------");

        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    
    static void bookRoom() {

        System.out.println("\n--------- BOOK ROOM ---------");

        viewRooms();

        System.out.print("\nEnter room number: ");
        int roomNumber = sc.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.roomNumber == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room does not exist!");
            return;
        }

        if (!selectedRoom.available) {
            System.out.println("Room is already booked!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        Customer customer = new Customer(
            customerId,
            name,
            phone,
            roomNumber,
            days
        );

        customers.add(customer);

        selectedRoom.available = false;

        System.out.println("\nRoom booked successfully!");
        System.out.println("Customer ID: " + customerId);

        customerId++;
    }

    
    static void viewCustomers() {

        System.out.println("\n--------- CUSTOMER DETAILS ---------");

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {
            customer.displayCustomer();
            System.out.println("----------------------------");
        }
    }

    
    static void checkout() {

        System.out.println("\n--------- CHECKOUT ---------");

        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();

        Customer selectedCustomer = null;

        for (Customer customer : customers) {

            if (customer.id == id) {
                selectedCustomer = customer;
                break;
            }
        }

        if (selectedCustomer == null) {
            System.out.println("Customer not found!");
            return;
        }

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.roomNumber == selectedCustomer.roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        double bill = selectedRoom.price * selectedCustomer.days;

        System.out.println("\n========== FINAL BILL ==========");
        System.out.println("Customer Name : " + selectedCustomer.name);
        System.out.println("Room Number   : " + selectedCustomer.roomNumber);
        System.out.println("Room Type     : " + selectedRoom.type);
        System.out.println("Price/Day     : ₹" + selectedRoom.price);
        System.out.println("Days Stayed   : " + selectedCustomer.days);
        System.out.println("--------------------------------");
        System.out.println("Total Bill    : ₹" + bill);
        System.out.println("================================");

        selectedRoom.available = true;
        customers.remove(selectedCustomer);

        System.out.println("Checkout successful!");
    }
}