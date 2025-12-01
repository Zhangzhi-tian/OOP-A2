// Employee.java (Inherits Person, manages staff information)
public class Employee extends Person {
    // 2 exclusive instance variables
    private String employeeRole; // Job role (e.g., Roller Coaster Operator, Safety Officer)
    private boolean isAvailable; // Whether the employee is on duty

    // Default constructor
    public Employee() {}

    // Parameterized constructor (initializes own and parent class attributes)
    public Employee(String name, int age, String id, String employeeRole, boolean isAvailable) {
        super(name, age, id);
        this.employeeRole = employeeRole;
        this.isAvailable = isAvailable;
    }

    // Getters and Setters
    public String getEmployeeRole() {
        return employeeRole;
    }

    public void setEmployeeRole(String employeeRole) {
        this.employeeRole = employeeRole;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return super.toString() + ", Role: " + employeeRole + ", On Duty: " + (isAvailable ? "Yes" : "No");
    }
}