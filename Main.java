
import java.util.Scanner;

public class Main {

    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        while (true) {

            System.out.println("\n================================");
            System.out.println("     TRAIN TICKET BOOKING");
            System.out.println("================================");
            System.out.println("1. Admin");
            System.out.println("2. Passenger");
            System.out.println("3. Exit");
            System.out.print("\nChoose an interface: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter admin password: ");
                    String password = sc.nextLine();

                    if (password.equals(ADMIN_PASSWORD)) {
                        adminMenu(sc, service);
                    } else {
                        System.out.println("Invalid admin password!");
                    }
                    break;

                case 2:
                    passengerMenu(sc, service);
                    break;

                case 3:
                    System.out.println("Thank you for using Railway Booking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void adminMenu(Scanner sc, BookingService service) {

        while (true) {

            System.out.println("\n===== ADMIN INTERFACE =====");
            System.out.println("1. Add Train");
            System.out.println("2. View All Trains");
            System.out.println("3. Back");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Train ID: ");
                    int trainId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter train name: ");
                    String trainName = sc.nextLine();

                    System.out.print("Enter source: ");
                    String source = sc.nextLine();

                    System.out.print("Enter destination: ");
                    String destination = sc.nextLine();

                    System.out.print("Enter available seats: ");
                    int availableSeats = sc.nextInt();

                    System.out.print("Enter fare: ");
                    double fare = sc.nextDouble();
                    sc.nextLine();

                    service.addTrain(trainId, trainName, source,
                            destination, availableSeats, fare);
                    break;

                case 2:
                    service.viewTrains();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void passengerMenu(Scanner sc, BookingService service) {

        while (true) {

            System.out.println("\n===== PASSENGER INTERFACE =====");
            System.out.println("1. View All Trains");
            System.out.println("2. Search Trains");
            System.out.println("3. Check Seat Availability");
            System.out.println("4. Book Ticket");
            System.out.println("5. View Booking Details");
            System.out.println("6. View All Bookings");
            System.out.println("7. Cancel Ticket");
            System.out.println("8. Back");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    service.viewTrains();
                    break;

                case 2:
                    System.out.print("Enter source: ");
                    String source = sc.nextLine();

                    System.out.print("Enter destination: ");
                    String destination = sc.nextLine();

                    service.searchTrain(source, destination);
                    break;

                case 3:
                    System.out.print("Enter Train ID: ");
                    int trainId = sc.nextInt();
                    sc.nextLine();

                    service.checkAvailability(trainId);
                    break;

                case 4:
                    System.out.print("Enter Train ID: ");
                    trainId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter passenger name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter number of seats: ");
                    int seats = sc.nextInt();
                    sc.nextLine();

                    service.bookTicket(trainId, name, age, gender, seats);
                    break;

                case 5:
                    System.out.print("Enter PNR: ");
                    int pnr = sc.nextInt();
                    sc.nextLine();

                    service.viewBooking(pnr);
                    break;

                case 6:
                    service.viewAllBookings();
                    break;

                case 7:
                    System.out.print("Enter PNR: ");
                    pnr = sc.nextInt();
                    sc.nextLine();

                    service.cancelBooking(pnr);
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
  