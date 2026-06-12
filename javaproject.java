class Passenger {
    private String name;
    private int id;
    public Passenger(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
class Flight {
    private final int MAX_SEATS;
    private Passenger[] seats;

    public Flight(int maxSeats) {
        MAX_SEATS = maxSeats;
        seats = new Passenger[MAX_SEATS];
        System.out.println("Flight created with " + MAX_SEATS + " seats");
    }

    public boolean bookSeat(Passenger p) {
        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] != null && seats[i].getId() == p.getId()) {
                System.out.println("Passenger already booked");
                return false;
            }
        }
        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] == null) {
                seats[i] = p;
                System.out.println(p.getName() + " booked successfully");
                return true;
            }
        }
        System.out.println("Flight Full");
        return false;
    }
    public void displaySeats() {
        System.out.println("\nSeat Status");

        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] == null) {
                System.out.println("Seat " + (i + 1) + " Empty");
            } else {
                System.out.println("Seat " + (i + 1) + " " + seats[i].getName());
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Flight flight = new Flight(5);
        Passenger p1 = new Passenger("Aman", 1);
        Passenger p2 = new Passenger("Rahul", 2);
        Passenger p3 = new Passenger("Riya", 3);
        flight.bookSeat(p1);
        flight.bookSeat(p2);
        flight.bookSeat(p3);
        flight.displaySeats();
    }
}
