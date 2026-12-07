class Student {
    void display() {
        System.out.println(age);
    }

    int age = 21;       // Instance variable
    String name;        // Instance variable

}


public class instancevar {
        static void hello() {
            int a = 0;
            System.out.println("hello" + a);
        }

    public static void main(String[] args) {
        Student one = new Student();
        one.display();

        hello();
    }
}
