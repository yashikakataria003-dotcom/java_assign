import java.util.Scanner;

public class Simpleinterest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int p = in.nextInt();
        int r = in.nextInt();
        int t = in.nextInt();
        float s = (float) (p*r*t)/100;
        System.out.println(s);
    }
}
