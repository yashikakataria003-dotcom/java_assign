import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = 0;
        int b = 1;
        int n = in.nextInt();
        for (int i = 0; i <= n; i++) {
            System.out.print(a + " ");
            int next = a+b;
            a = b;
            b = next;

        }
    }
}
