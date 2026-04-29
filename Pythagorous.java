import java.util.Scanner;

public class Pythagorous {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        if (((a*a)+(b*b)==(c*c)) || ((c*c)+(b*b)==(a*a)) || ((a*a)+(c*c)==(b*b))) {
            System.out.println("Pythagorous triplet");
        }
        else {
            System.out.println("not");
        }
    }
}
