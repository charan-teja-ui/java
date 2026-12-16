
class MissingNumber {
    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 5, 6};
        int n = 6, sum = 0;

        int expected = n * (n + 1) / 2;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("Missing Number = " + (expected - sum));
    }
}
