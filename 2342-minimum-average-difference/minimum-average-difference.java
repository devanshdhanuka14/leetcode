class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long avg1 = leftSum / (i + 1);
            long avg2 = 0;

            if (i != n - 1) {
                long rightSum = totalSum - leftSum;
                avg2 = rightSum / (n - i - 1);
            }

            long diff = Math.abs(avg1 - avg2);

            if (diff < min) {
                min = diff;
                index = i;
            }
        }

        return index;
    }
}