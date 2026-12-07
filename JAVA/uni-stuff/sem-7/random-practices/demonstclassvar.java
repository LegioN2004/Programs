class demonstclassvar {
    int rollNo;
    static String college = "ABC";

    public static void main(String[] args) {
        demonstclassvar s1 = new demonstclassvar();
        demonstclassvar s2 = new demonstclassvar();

        s1.rollNo = 101;
        s2.rollNo = 102;

        System.out.println(s1.rollNo);
        System.out.println(s2.rollNo);

        System.out.println(demonstclassvar.college);

        demonstclassvar.college = "XYZ";

        System.out.println(s1.college);
        System.out.println(s2.college);
    }
}
