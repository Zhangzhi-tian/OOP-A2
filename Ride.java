// Ride.java (Ride class, implements interface + collection management + I/O operations)
import java.io.*;
import java.util.*;

public class Ride implements RideInterface {
    // 3 instance variables (including 1 Employee type)
    private String rideName; // Ride name
    private String rideType; // Ride type (e.g., Roller Coaster, Water Ride)
    private Employee operator; // Ride operator (Employee type, controls ride availability)

    // Part 3: Waiting Queue (FIFO, implemented with Queue)
    private Queue<Visitor> waitingQueue;

    // Part 4A: Ride History (implemented with LinkedList)
    private LinkedList<Visitor> rideHistory;

    // Part 5: Ride cycle-related variables
    private int maxRider; // Maximum riders per cycle
    private int numOfCycles; // Number of cycles completed (default: 0)

    // Default constructor
    public Ride() {
        this.waitingQueue = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
        this.numOfCycles = 0;
    }

    // Parameterized constructor
    public Ride(String rideName, String rideType, Employee operator, int maxRider) {
        this();
        this.rideName = rideName;
        this.rideType = rideType;
        this.operator = operator;
        this.maxRider = maxRider;
    }

    // Getters and Setters
    public String getRideName() {
        return rideName;
    }

    public void setRideName(String rideName) {
        this.rideName = rideName;
    }

    public String getRideType() {
        return rideType;
    }

    public void setRideType(String rideType) {
        this.rideType = rideType;
    }

    public Employee getOperator() {
        return operator;
    }

    public void setOperator(Employee operator) {
        this.operator = operator;
    }

    public int getMaxRider() {
        return maxRider;
    }

    public void setMaxRider(int maxRider) {
        if (maxRider >= 1) {
            this.maxRider = maxRider;
        } else {
            System.out.println("Maximum riders per cycle must be at least 1!");
        }
    }

    public int getNumOfCycles() {
        return numOfCycles;
    }

    // ==================== Part 3: Waiting Queue Management ====================
    @Override
    public void addVisitorToQueue(Visitor visitor) {
        if (visitor != null) {
            waitingQueue.offer(visitor);
            System.out.println("✅ Visitor " + visitor.getName() + " has been added to " + rideName + " waiting queue");
        } else {
            System.out.println("❌ Invalid visitor, cannot add to queue");
        }
    }

    @Override
    public void removeVisitorFromQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("❌ " + rideName + " waiting queue is empty, cannot remove visitor");
            return;
        }
        Visitor removed = waitingQueue.poll();
        System.out.println("✅ Visitor " + removed.getName() + " has been removed from " + rideName + " queue");
    }

    @Override
    public void printQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("📭 " + rideName + " waiting queue is empty");
            return;
        }
        System.out.println("\n📋 " + rideName + " Waiting Queue (" + waitingQueue.size() + " visitors):");
        int index = 1;
        for (Visitor visitor : waitingQueue) {
            System.out.println(index + ". " + visitor);
            index++;
        }
        System.out.println();
    }

    // ==================== Part 4A: Ride History Management ====================
    @Override
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor != null) {
            rideHistory.add(visitor);
            System.out.println("✅ Visitor " + visitor.getName() + " has been added to " + rideName + " ride history");
        } else {
            System.out.println("❌ Invalid visitor, cannot add to history");
        }
    }

    @Override
    public boolean checkVisitorFromHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("❌ Invalid visitor, cannot check history");
            return false;
        }
        boolean exists = rideHistory.contains(visitor);
        if (exists) {
            System.out.println("✅ Visitor " + visitor.getName() + " has ridden " + rideName + " before");
        } else {
            System.out.println("❌ Visitor " + visitor.getName() + " has never ridden " + rideName);
        }
        return exists;
    }

    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.println("📊 Total visitors in " + rideName + " history: " + count);
        return count;
    }

    @Override
    public void printRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("📭 " + rideName + " ride history is empty");
            return;
        }
        System.out.println("\n📜 " + rideName + " Ride History (" + rideHistory.size() + " visitors):");
        Iterator<Visitor> iterator = rideHistory.iterator();
        int index = 1;
        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            System.out.println(index + ". " + visitor);
            index++;
        }
        System.out.println();
    }

    // ==================== Part 4B: Ride History Sorting (Comparator) ====================
    // Sort method: Uses custom Comparator
    public void sortRideHistory(Comparator<Visitor> comparator) {
        if (rideHistory.isEmpty()) {
            System.out.println("❌ Ride history is empty, no need to sort");
            return;
        }
        Collections.sort(rideHistory, comparator);
        System.out.println("✅ " + rideName + " ride history has been sorted");
    }

    // ==================== Part 5: Run a Ride Cycle ====================
    @Override
    public void runOneCycle() {
        // Check if operator is available
        if (operator == null || !operator.isAvailable()) {
            System.out.println("❌ " + rideName + " cannot run: No available operator");
            return;
        }
        // Check if waiting queue is empty
        if (waitingQueue.isEmpty()) {
            System.out.println("❌ " + rideName + " cannot run: Waiting queue is empty");
            return;
        }

        System.out.println("\n🚀 " + rideName + " starting cycle " + (numOfCycles + 1) + " (Max riders: " + maxRider + ")");
        int ridersThisCycle = 0;

        // Extract visitors from queue (up to maxRider)
        while (!waitingQueue.isEmpty() && ridersThisCycle < maxRider) {
            Visitor visitor = waitingQueue.poll();
            addVisitorToHistory(visitor); // Add to ride history
            ridersThisCycle++;
        }

        numOfCycles++;
        System.out.println("✅ " + rideName + " cycle " + numOfCycles + " completed. Riders this cycle: " + ridersThisCycle + "\n");
    }

    // ==================== Part 6: Export Ride History to CSV File ====================
    public void exportRideHistory(String filePath) {
        if (rideHistory.isEmpty()) {
            System.out.println("❌ Ride history is empty, no need to export");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Write file header (optional)
            writer.write("Name,Age,ID,TicketType,TicketPrice");
            writer.newLine();

            // Write each visitor's data (CSV format: comma-separated)
            for (Visitor visitor : rideHistory) {
                String line = String.join(",",
                        visitor.getName(),
                        String.valueOf(visitor.getAge()),
                        visitor.getId(),
                        visitor.getTicketType(),
                        String.valueOf(visitor.getTicketPrice())
                );
                writer.write(line);
                writer.newLine();
            }
            System.out.println("✅ Ride history exported to: " + filePath);
        } catch (IOException e) {
            System.out.println("❌ Export failed: " + e.getMessage());
        }
    }

    // ==================== Part 7: Import Ride History from CSV File ====================
    public void importRideHistory(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("❌ Import failed: File does not exist");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine(); // Skip header line

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // Split CSV data
                String[] parts = line.split(",");
                if (parts.length != 5) {
                    System.out.println("❌ Skipping invalid data line: " + line);
                    continue;
                }

                // Parse data and create Visitor object
                String name = parts[0];
                int age = Integer.parseInt(parts[1]);
                String id = parts[2];
                String ticketType = parts[3];
                double ticketPrice = Double.parseDouble(parts[4]);

                Visitor visitor = new Visitor(name, age, id, ticketType, ticketPrice);
                rideHistory.add(visitor);
            }
            System.out.println("✅ Imported " + rideHistory.size() + " ride records from: " + filePath);
        } catch (IOException e) {
            System.out.println("❌ Import failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("❌ Import failed: Invalid data format");
        }
    }
}