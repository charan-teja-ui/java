import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;

        while(n > 0) {
            if(n % 2 == 1) {
                count++;
            }
            n = n / 2;
        }

        if(count % 2 == 0) {
            System.out.println("Evil Number");
        } else {
            System.out.println("Not an Evil Number");
        }

        sc.close();
    }
}
