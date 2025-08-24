import java.util.*;

interface ReservationActions {
    void bookTicket();
    void cancelTicket();
    void displayBookingDetails();
}

abstract class Flight implements ReservationActions {
    private String flightNumber;
    private String departure;
    private String arrival;
    private int seatsAvailable;
    protected int bookedSeats = 0;

    public Flight(String flightNumber, String departure, String arrival, int seatsAvailable) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.seatsAvailable = seatsAvailable;
    }

    public boolean checkAvailability() {
        return seatsAvailable > 0;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDeparture() {
        return departure;
    }

    public String getArrival() {
        return arrival;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void reduceSeat() {
        seatsAvailable--;
        bookedSeats++;
    }

    public void increaseSeat() {
        seatsAvailable++;
        bookedSeats--;
    }
}

class DomesticFlight extends Flight {
    public DomesticFlight(String flightNumber, String departure, String arrival, int seatsAvailable) {
        super(flightNumber, departure, arrival, seatsAvailable);
    }

    public void bookTicket() {
        if (checkAvailability()) {
            reduceSeat();
            System.out.println("Ticket booked successfully.");
        } else {
            System.out.println("Booking failed. No seats available.");
        }
    }

    public void cancelTicket() {
        if (bookedSeats > 0) {
            increaseSeat();
            System.out.println("Ticket canceled successfully.");
        } else {
            System.out.println("Cancellation failed. No bookings found.");
        }
    }

    public void displayBookingDetails() {
        System.out.println("Flight Number: " + getFlightNumber());
        System.out.println("From: " + getDeparture() + " To: " + getArrival());
        System.out.println("Available Seats: " + getSeatsAvailable());
        System.out.println("Booked Seats: " + bookedSeats);
        System.out.println("--------------------------");
    }
}

public class FlightManager {
    public static void main(String[] args) {
        List<DomesticFlight> flights = new ArrayList<>();
        flights.add(new DomesticFlight("PK101", "Karachi", "Lahore", 2));
        flights.add(new DomesticFlight("PK202", "Islamabad", "Multan", 1));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("1. Search Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Show Booking Details");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Available Flights:");
                    for (DomesticFlight f : flights) {
                        if (f.checkAvailability()) {
                            System.out.println(f.getFlightNumber() + " - " + f.getDeparture() + " to " + f.getArrival());
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Flight Number to Book: ");
                    String bookNum = scanner.nextLine();
                    try {
                        DomesticFlight flightToBook = findFlight(bookNum, flights);
                        flightToBook.bookTicket();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter Flight Number to Cancel: ");
                    String cancelNum = scanner.nextLine();
                    try {
                        DomesticFlight flightToCancel = findFlight(cancelNum, flights);
                        flightToCancel.cancelTicket();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    for (DomesticFlight f : flights) {
                        f.displayBookingDetails();
                    }
                    break;

                case 5:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }

    public static DomesticFlight findFlight(String flightNumber, List<DomesticFlight> flights) throws Exception {
        for (DomesticFlight f : flights) {
            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return f;
            }
        }
        throw new Exception("Flight not found.");
    }
}