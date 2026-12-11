import java.util.Scanner;

class StringDemo {
    public static void main(String[] args) {

        String s1 = "Welcome";
        String s2 = "Java Programming";

        System.out.println("First String: " + s1);
        System.out.println("Second String: " + s2);
        System.out.println("Length: " + s1.length());
        System.out.println("Concatenation: " + s1.concat(s2));
        System.out.println("Character: " + s1.charAt(2));
        System.out.println("Equals: " + s1.equals(s2));

        int num = 50;
        Integer obj = num;

        System.out.println("Boxing: " + obj);

        int value = obj;
        System.out.println("Unboxing: " + value);
    }
}
