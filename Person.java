// Person.java (Abstract class, cannot be instantiated)
public abstract class Person {
    // 3 instance variables
    private String name;
    private int age;
    private String id; // ID number (ID card/employee ID/visitor ID)

    // Default constructor
    public Person() {}

    // Parameterized constructor
    public Person(String name, int age, String id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age < 120) { // Basic data validation
            this.age = age;
        } else {
            System.out.println("Invalid age input!");
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Override toString for detailed printing
    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", ID: " + id;
    }
}