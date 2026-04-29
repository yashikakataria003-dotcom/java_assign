import java.util.Scanner;

public class Operations {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        String s = in.next();
        if (s.equals("+")) {
            System.out.println(a+b);
        }
        else if(s.equals("-")) {
            System.out.println(a-b);
        } else if (s.equals("*")) {
            System.out.println(a*b);
        } else if (s.equals("/")) {
            if (b != 0) {
                System.out.println(a / b);
            }
        }else {
            System.out.println("invalid input");
        }
    }
}