class instancevar2 {
    int age = 21;           // Instance variable

    void display() {
        int marks = 90;     // Local variable

        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
}
