
import java.util.Scanner;

public class CircularPrime {

    static boolean isPrime(int n) {
        if (n < 2)
            return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int digits = 0;
        int divisor = 1;

        while (temp > 0) {
            digits++;
            divisor *= 10;
            temp /= 10;
        }

        divisor /= 10;
        temp = n;

        boolean circular = true;

        for (int i = 0; i < digits; i++) {
            if (!isPrime(temp)) {
                circular = false;
                break;
            }

            temp = (temp % 10) * divisor + temp / 10;
        }

        if (circular)
            System.out.println(n + " is a Circular Prime");
        else
            System.out.println(n + " is not a Circular Prime");

        sc.close();
    }
}
