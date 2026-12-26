
public class Booking {

    private int pnr;
    private Train train;
    private Passenger passenger;
    private int seatsBooked;
    private double totalFare;
    private String status;

    public Booking(int pnr, Train train,
                   Passenger passenger, int seatsBooked) {

        this.pnr = pnr;
        this.train = train;
        this.passenger = passenger;
        this.seatsBooked = seatsBooked;
        this.totalFare = train.getFare() * seatsBooked;
        this.status = "CONFIRMED";
    }

    public int getPnr() {
        return pnr;
    }

    public Train getTrain() {
        return train;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public String getStatus() {
        return status;
    }

    public void cancelBooking() {
        if (status.equals("CONFIRMED")) {
            status = "CANCELLED";
            train.cancelSeats(seatsBooked);
        }
    }

    public void displayBooking() {

        System.out.println("\n----- BOOKING DETAILS -----");

        System.out.println("PNR: " + pnr);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Age: " + passenger.getAge());
        System.out.println("Gender: " + passenger.getGender());
        System.out.println("Train: " + train.getTrainName());
        System.out.println("Source: " + train.getSource());
        System.out.println("Destination: " + train.getDestination());
        System.out.println("Seats: " + seatsBooked);
        System.out.println("Total Fare: Rs." + totalFare);
        System.out.println("Status: " + status);
    }
}
  