class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] updated = Arrays.copyOf(nums, nums.length);

        for (int j = 0; j < k; j++) {
            updated = Arrays.copyOf(nums, nums.length);

            for (int i = 0; i < nums.length; i++) {
                if (i != 0 && nums[i] > nums[i - 1]) {
                    updated[i]++;
                }

                if (i != nums.length - 1 && nums[i] <= nums[i + 1]) {
                    updated[i]--;
                }
            }

            nums = updated;
        }

        return nums;
    }
}