import java.util.Scanner;

public class MiddleCharacter {

    public static String findMiddle(String str) {
        int length = str.length();

        if (length % 2 == 0)
            return "" + str.charAt(length/2 - 1) + str.charAt(length/2);
        else
            return "" + str.charAt(length/2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();

        System.out.println("Middle character(s): " + findMiddle(input));
    }
}