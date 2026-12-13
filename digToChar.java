import java.util.*;

public class Main {
    public static String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for(int i = 1; i < arr.length; i += 2) {
            int x = arr[i] - '0';
            arr[i] = (char)(arr[i - 1] + x);
        }

        return new String(arr);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(replaceDigits(s));

        sc.close();
    }
}
