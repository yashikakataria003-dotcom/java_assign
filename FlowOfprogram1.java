import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FlowOfprogram1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter a year : ");
        int n = in.nextInt();
        if ((n%4==0 && n%100!=0) || (n%400==0)) {
            System.out.println("Leap year");
        }
        else {
            System.out.println("not a leap year");
        }

    }
}