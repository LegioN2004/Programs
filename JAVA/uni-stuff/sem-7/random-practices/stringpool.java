public class stringpool {
    public static void main(String[] args) {
        String s1 = "new";
        String s2 = "new";
        String s3 = "new";
        String s4 = new String("new");
        String s5 = s1.intern();
        s5 = "gahori";
        s2 = "gahori";
        // s1 = "hello";

        System.out.println(s1 + s2 + s3);
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s4));
        System.out.println(s4.equals(s5));
        System.out.println(s1 == s5);
        System.out.println(s4 == s5);
        System.out.println(s5);
        System.out.println(s2);
    }
}
