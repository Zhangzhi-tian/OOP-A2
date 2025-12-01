// Visitor.java (Inherits Person, manages visitor information)
public class Visitor extends Person {
    // 2 exclusive instance variables
    private String ticketType; // Ticket type (e.g., One-Day Pass, Annual Pass)
    private double ticketPrice; // Ticket price

    // Default constructor
    public Visitor() {}

    // Parameterized constructor (initializes own and parent class attributes)
    public Visitor(String name, int age, String id, String ticketType, double ticketPrice) {
        super(name, age, id);
        this.ticketType = ticketType;
        this.ticketPrice = ticketPrice;
    }

    // Getters and Setters
    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice >= 0) {
            this.ticketPrice = ticketPrice;
        } else {
            System.out.println("Ticket price cannot be negative!");
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Ticket Type: " + ticketType + ", Ticket Price: $" + ticketPrice;
    }
}