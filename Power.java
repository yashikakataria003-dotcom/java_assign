import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int pow = in.nextInt();
        int d = 1;
        for (int i = 1; i <= pow ; i++) {
             d = d*num;

        }
        System.out.println(d);
    }
}
