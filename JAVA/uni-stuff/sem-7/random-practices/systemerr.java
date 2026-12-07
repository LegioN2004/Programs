class systemerr {
    public static void main(String[] args) {
        int age = -5;

        System.out.println("Checking age");

        if (age < 0) {
            System.err.println("Error: Invalid age");
        } else {
            System.out.println("Age: " + age);
        }
    }
}
