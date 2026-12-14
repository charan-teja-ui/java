
import java.util.Scanner;

public class Disarium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int count = 0, sum = 0;

        int t = n;

        while (t > 0) {
            count++;
            t /= 10;
        }

        t = n;

        while (t > 0) {
            int digit = t % 10;
            int power = 1;

            for (int i = 1; i <= count; i++) {
                power *= digit;
            }

            sum += power;
            count--;
            t /= 10;
        }

        if (sum == n)
            System.out.println(n + " is a Disarium Number");
        else
            System.out.println(n + " is not a Disarium Number");
    }
}
