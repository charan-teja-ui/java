
public class Main {

    public static int minimumAverageDifference(int[] nums) {
        long total = 0;
        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = (total - leftSum) / (nums.length - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {2, 5, 3, 9, 5, 3};

        System.out.println(minimumAverageDifference(nums));
    }
}
