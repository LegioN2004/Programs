class instancerr {
    int a;             // Instance variable

    void display() {
        int b;         // Local variable

        System.out.println(a); // Valid, prints 0
        System.out.println(b); // Compilation error
    }
}
