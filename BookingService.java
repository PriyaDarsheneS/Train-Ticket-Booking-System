
import java.util.ArrayList;
public class BookingService {
    private ArrayList<Train> trains = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();
    private int pnrCounter = 1001;

    public BookingService() {

        trains.add(new Train(101, "Cheran Express",
                "Coimbatore", "Chennai", 100, 500));

        trains.add(new Train(102, "Intercity Express",
                "Coimbatore", "Bangalore", 80, 450));

        trains.add(new Train(103, "Pandian Express",
                "Madurai", "Chennai", 90, 600));

        trains.add(new Train(104, "Shatabdi Express",
                "Chennai", "Bangalore", 70, 750));
    }

    // Add a train (admin operation)
    public void addTrain(int trainId, String trainName,
                         String source, String destination,
                         int availableSeats, double fare) {

        for (Train train : trains) {
            if (train.getTrainId() == trainId) {
                System.out.println("Train ID already exists!");
                return;
            }
        }

        if (availableSeats < 0 || fare < 0) {
            System.out.println("Seats and fare cannot be negative!");
            return;
        }

        trains.add(new Train(trainId, trainName, source,
                destination, availableSeats, fare));

        System.out.println("Train added successfully!");
    }

    // View all trains
    public void viewTrains() {

        System.out.println("\n----- AVAILABLE TRAINS -----");
        System.out.println("ID | Name | Source | Destination | Seats | Fare");

        for (Train train : trains) {
            train.displayTrain();
        }
    }

    // Search train
    public void searchTrain(String source, String destination) {

        boolean found = false;

        for (Train train : trains) {

            if (train.getSource().equalsIgnoreCase(source) &&
                train.getDestination().equalsIgnoreCase(destination)) {

                train.displayTrain();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No trains found!");
        }
    }

    // Check availability
    public void checkAvailability(int trainId) {

        for (Train train : trains) {

            if (train.getTrainId() == trainId) {

                System.out.println("Available seats: " +
                        train.getAvailableSeats());
                return;
            }
        }

        System.out.println("Train not found!");
    }

    // Book ticket
    public void bookTicket(int trainId, String name,
                           int age, String gender, int seats) {

        Train selectedTrain = null;

        for (Train train : trains) {

            if (train.getTrainId() == trainId) {
                selectedTrain = train;
                break;
            }
        }

        if (selectedTrain == null) {
            System.out.println("Train not found!");
            return;
        }

        if (age < 1 || age > 120) {
            System.out.println("Invalid passenger age!");
            return;
        }

        if (seats <= 0) {
            System.out.println("Invalid number of seats!");
            return;
        }

        if (selectedTrain.getAvailableSeats() < seats) {
            System.out.println("Not enough seats available!");
            return;
        }

        Passenger passenger =
                new Passenger(pnrCounter, name, age, gender);

        selectedTrain.bookSeats(seats);

        Booking booking =
                new Booking(pnrCounter, selectedTrain, passenger, seats);

        bookings.add(booking);

        System.out.println("\nTicket booked successfully!");

        booking.displayBooking();

        pnrCounter++;
    }

    // View booking using PNR
    public void viewBooking(int pnr) {

        for (Booking booking : bookings) {

            if (booking.getPnr() == pnr) {
                booking.displayBooking();
                return;
            }
        }

        System.out.println("Booking not found!");
    }

    // View all bookings
    public void viewAllBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    // Cancel booking
    public void cancelBooking(int pnr) {

        for (Booking booking : bookings) {

            if (booking.getPnr() == pnr) {

                if (booking.getStatus().equals("CANCELLED")) {
                    System.out.println("Ticket already cancelled!");
                    return;
                }

                booking.cancelBooking();

                System.out.println("Ticket cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking not found!");
    }
}
  