import java.util.Scanner;

public class Currency {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int rs = in.nextInt();
        System.out.println("currency in rupees " + rs);
        float usd = (float)(rs*0.0113);
        System.out.print("currency in usd " + usd);
    }
}
