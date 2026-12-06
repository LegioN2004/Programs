class Student {
    // 1. Private variables (hidden from direct outside access)
    private String name;
    private int age;

    // 2. Public Getter for 'name' (reads the value)
    public String Name() {
        return name;
    }

    // 3. Public Setter for 'name' (updates the value)
    public void setName(String name) {
        this.name = name;
    }

    // Public Getter for 'age'
    public int getAge() {
        return age;
    }

    // Public Setter for 'age' with validation
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age! Must be positive.");
        }
    }
}

public class getterMethod {
    public static void main(String[] args) {
        Student s = new Student();

        // s.age = -5;  --> COMPILE ERROR (age is private)

        // Setting values safely through setters
        s.setName("Rahul");
        s.setAge(-5);   // Blocked by validation
        s.setAge(21);   // Accepted

        // Reading values through getters
        System.out.println("Name: " + s.Name());
        System.out.println("Age: " + s.getAge());
    }
}
