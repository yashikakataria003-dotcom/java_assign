import java.util.Scanner;

public class Armgstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int s = in.nextInt();
        int e = in.nextInt();
//        int n = in.nextInt();
        for (int i = s; i <= e ; i++) {
            int n = i;
            int sum = 0;
            while (n>0) {
                int d = n%10;
                sum += d*d*d;
                n = n/10;

        }
//        int t = n;
//        int sum = 0;
//        while (n>0) {
//            int d = n%10;
//            sum += d*d*d;
//            n = n/10;
//        }
        if(sum == i) {
            System.out.println(i);
        }
        }

    }
}
