import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    boolean isBooked;

    Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create rooms
        Room[] rooms = {
            new Room(101, "Standard"),
            new Room(102, "Deluxe"),
            new Room(103, "Suite")
        };

        int choice;

        do {
            System.out.println("\n🏨 HOTEL RESERVATION SYSTEM");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Rooms:");
                    for (Room r : rooms) {
                        System.out.println("Room " + r.roomNumber + 
                                           " | Type: " + r.roomType + 
                                           " | Status: " + (r.isBooked ? "Booked" : "Available"));
                    }
                    break;

                case 2:
                    System.out.print("Enter room number to book: ");
                    int bookRoom = sc.nextInt();
                    boolean booked = false;

                    for (Room r : rooms) {
                        if (r.roomNumber == bookRoom && !r.isBooked) {
                            r.isBooked = true;
                            System.out.println("✅ Room booked successfully!");
                            booked = true;
                            break;
                        }
                    }

                    if (!booked) {
                        System.out.println("❌ Room not available or already booked.");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel booking: ");
                    int cancelRoom = sc.nextInt();
                    boolean cancelled = false;

                    for (Room r : rooms) {
                        if (r.roomNumber == cancelRoom && r.isBooked) {
                            r.isBooked = false;
                            System.out.println("✅ Booking cancelled successfully!");
                            cancelled = true;
                            break;
                        }
                    }

                    if (!cancelled) {
                        System.out.println("❌ No booking found for this room.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system 😊");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
