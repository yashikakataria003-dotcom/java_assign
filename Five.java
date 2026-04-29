import java.util.Scanner;

public class Five {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0;
        while (true) {
//            System.out.println();
            String input = in.next();
            if (input.equalsIgnoreCase("x")) {
                break;
            }
            try {
            int num = Integer.parseInt(input);
            sum += num;

        }
        catch(NumberFormatException e) {
            System.out.println("invalid input");
        }
    }
        System.out.println(sum);
    }

}
