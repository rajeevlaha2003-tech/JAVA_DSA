import java.util.*;
 public class ReverseNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("");
        int t = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < t; i++) {
            System.out.print(" ");
            String fullName = sc.nextLine();
            String[] names = fullName.split(" ");
            String firstName = names[0];
            String lastName = names[1];
            String reversedFirstName = reverseString(firstName);
            String reversedLastName = reverseString(lastName);
            System.out.println(reversedFirstName + " " + reversedLastName);
        }
        sc.close();
    }
    static String reverseString(String s) {
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }
        return rev;
    }
}