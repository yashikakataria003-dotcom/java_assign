import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int max = a;
        if (b>max) {
            System.out.println("max is " + b);
        }
        else {
            System.out.println("max is " + a);
        }
    }
}
