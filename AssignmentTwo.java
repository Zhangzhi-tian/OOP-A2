// AssignmentTwo.java (Main class with test methods for all parts)
public class AssignmentTwo {
    public static void main(String[] args) {
        AssignmentTwo tester = new AssignmentTwo();

        // Test all parts in order
        tester.partThree();
        tester.partFourA();
        tester.partFourB();
        tester.partFive();
        tester.partSix();
        tester.partSeven();
    }

    // ==================== Part 3: Test Waiting Queue ====================
    public void partThree() {
        System.out.println("==================== Part 3: Waiting Queue Test ====================");
        // Create operator
        Employee operator = new Employee("Zhang San", 30, "EMP001", "Roller Coaster Operator", true);
        // Create ride
        Ride rollerCoaster = new Ride("Thunder Coaster", "Roller Coaster", operator, 2);

        // Add 5 visitors to queue
        rollerCoaster.addVisitorToQueue(new Visitor("Jack", 25, "VIS001", "One-Day Pass", 59.99));
        rollerCoaster.addVisitorToQueue(new Visitor("Sharon", 22, "VIS002", "One-Day Pass", 59.99));
        rollerCoaster.addVisitorToQueue(new Visitor("Benny", 30, "VIS003", "Annual Pass", 199.99));
        rollerCoaster.addVisitorToQueue(new Visitor("Leo", 18, "VIS004", "Student Pass", 49.99));
        rollerCoaster.addVisitorToQueue(new Visitor("Lily", 28, "VIS005", "One-Day Pass", 59.99));

        // Print queue
        rollerCoaster.printQueue();

        // Remove 1 visitor
        rollerCoaster.removeVisitorFromQueue();

        // Print queue after removal
        rollerCoaster.printQueue();
    }

    // ==================== Part 4A: Test Ride History ====================
    public void partFourA() {
        System.out.println("\n==================== Part 4A: Ride History Test ====================");
        Ride waterRide = new Ride("Rapid Rapids", "Water Ride", null, 4);

        // Add 5 visitors to history
        Visitor v1 = new Visitor("Tom", 24, "VIS006", "One-Day Pass", 69.99);
        Visitor v2 = new Visitor("Sherly", 26, "VIS007", "Family Pass", 149.99);
        Visitor v3 = new Visitor("Ben", 35, "VIS008", "Annual Pass", 199.99);
        Visitor v4 = new Visitor("David", 21, "VIS009", "Student Pass", 59.99);
        Visitor v5 = new Visitor("Amy", 29, "VIS010", "One-Day Pass", 69.99);

        waterRide.addVisitorToHistory(v1);
        waterRide.addVisitorToHistory(v2);
        waterRide.addVisitorToHistory(v3);
        waterRide.addVisitorToHistory(v4);
        waterRide.addVisitorToHistory(v5);

        // Check if visitor exists in history
        waterRide.checkVisitorFromHistory(v2);
        waterRide.checkVisitorFromHistory(new Visitor("Mike", 20, "VIS011", "One-Day Pass", 69.99));

        // Print total number of visitors
        waterRide.numberOfVisitors();

        // Print history details (using Iterator)
        waterRide.printRideHistory();
    }

    // ==================== Part 4B: Test History Sorting ====================
    public void partFourB() {
        System.out.println("==================== Part 4B: History Sorting Test ====================");
        Ride ferrisWheel = new Ride("Giant Ferris Wheel", "Sightseeing Ride", null, 6);

        // Add 5 visitors
        ferrisWheel.addVisitorToHistory(new Visitor("Alice", 22, "VIS012", "One-Day Pass", 49.99));
        ferrisWheel.addVisitorToHistory(new Visitor("Bob", 30, "VIS013", "Annual Pass", 199.99));
        ferrisWheel.addVisitorToHistory(new Visitor("Charlie", 18, "VIS014", "Student Pass", 39.99));
        ferrisWheel.addVisitorToHistory(new Visitor("Diana", 25, "VIS015", "Family Pass", 129.99));
        ferrisWheel.addVisitorToHistory(new Visitor("Ethan", 35, "VIS016", "One-Day Pass", 49.99));

        // Print before sorting
        System.out.println("\nBefore sorting:");
        ferrisWheel.printRideHistory();

        // Sort using custom Comparator (age ascending + price descending)
        ferrisWheel.sortRideHistory(new VisitorComparator());

        // Print after sorting
        System.out.println("After sorting:");
        ferrisWheel.printRideHistory();
    }

    // ==================== Part 5: Test Ride Cycle ====================
    public void partFive() {
        System.out.println("==================== Part 5: Ride Cycle Test ====================");
        // Create on-duty operator
        Employee operator = new Employee("Li Si", 32, "EMP002", "Rapid Rapids Operator", true);
        Ride thunderstorm = new Ride("Thunder Storm", "Roller Coaster", operator, 4);

        // Add 10 visitors to queue
        for (int i = 1; i <= 10; i++) {
            thunderstorm.addVisitorToQueue(new Visitor(
                    "Visitor" + i,
                    18 + (i % 20), // Age between 18-37
                    "VIS" + String.format("%03d", 20 + i),
                    i % 2 == 0 ? "One-Day Pass" : "Student Pass",
                    i % 2 == 0 ? 59.99 : 49.99
            ));
        }

        // Print queue before cycle
        System.out.println("Queue before cycle:");
        thunderstorm.printQueue();

        // Run one cycle
        thunderstorm.runOneCycle();

        // Print queue and history after cycle
        System.out.println("Queue after cycle:");
        thunderstorm.printQueue();

        System.out.println("Ride history after cycle:");
        thunderstorm.printRideHistory();
    }

    // ==================== Part 6: Test Export History ====================
    public void partSix() {
        System.out.println("==================== Part 6: Export History Test ====================");
        Ride exportRide = new Ride("Carousel", "Kids Ride", null, 8);

        // Add 5 visitors
        exportRide.addVisitorToHistory(new Visitor("Xiao Ming", 8, "VIS031", "Kids Pass", 29.99));
        exportRide.addVisitorToHistory(new Visitor("Xiao Hong", 7, "VIS032", "Kids Pass", 29.99));
        exportRide.addVisitorToHistory(new Visitor("Xiao Gang", 9, "VIS033", "Kids Pass", 29.99));
        exportRide.addVisitorToHistory(new Visitor("Xiao Li", 6, "VIS034", "Kids Pass", 29.99));
        exportRide.addVisitorToHistory(new Visitor("Xiao Liang", 10, "VIS035", "Kids Pass", 29.99));

        // Export to CSV file (customize path as needed)
        exportRide.exportRideHistory("ride_history.csv");
    }

    // ==================== Part 7: Test Import History ====================
    public void partSeven() {
        System.out.println("\n==================== Part 7: Import History Test ====================");
        Ride importRide = new Ride("Import Test Ride", "Test Ride", null, 5);

        // Import from CSV file
        importRide.importRideHistory("ride_history.csv");

        // Verify import result
        importRide.numberOfVisitors();
        importRide.printRideHistory();
    }
}