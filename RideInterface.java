// RideInterface.java (Defines mandatory behaviors for rides)
public interface RideInterface {
    // Queue-related methods
    void addVisitorToQueue(Visitor visitor);
    void removeVisitorFromQueue();
    void printQueue();

    // Ride history-related methods
    void addVisitorToHistory(Visitor visitor);
    boolean checkVisitorFromHistory(Visitor visitor);
    int numberOfVisitors();
    void printRideHistory();

    // Ride operation method
    void runOneCycle();
}