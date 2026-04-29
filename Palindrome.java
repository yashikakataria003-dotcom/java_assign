import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        String rev = "";
        for (int i = s.length()-1 ; i >= 0; i--) {
            rev = rev + s.charAt(i);
            System.out.print(s.charAt(i));


        }
        System.out.println();
        if (s.equals(rev)) {
            System.out.println("pallindrome");
        }
        else {
            System.out.println("not palindrome");
        }

    }
}
