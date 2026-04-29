import java.util.Scanner;

public class Four {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int hcf = 1;
        int min = (a<b) ? a : b;
        for (int i = 1; i <= min ; i++) {
            if (a%i==0 && b%i==0) {
                hcf = i;
            }
        }
        int lcm = (a>b) ? a : b;
        while(true) {
            if (lcm%a==0 && lcm%b==0) {
                break;
            }
            lcm++;
        }
        System.out.println(hcf);
        System.out.println(lcm);
    }
}
