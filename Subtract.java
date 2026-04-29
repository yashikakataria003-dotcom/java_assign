import java.util.Scanner;

public class Subtract {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int sum = 0;
        int product = 1;
        while (n>0) {
            int d = n % 10;
            sum += d;
            product *= d;
            n = n/10;
        }
        if (sum>product) {
            System.out.println(sum-product);
        }
        else {
            System.out.println(product-sum);
        }

    }
}
