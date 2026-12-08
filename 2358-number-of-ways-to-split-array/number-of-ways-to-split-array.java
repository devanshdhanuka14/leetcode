class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        long totalsum = 0;
        long leftsum = 0;
        long rightsum = 0;
        int splits = 0;

        for(int i = 0; i<n; i++){
            totalsum += nums[i];
        }

        for(int i = 0; i<n-1; i++){
            leftsum += nums[i];

            rightsum = totalsum - leftsum;

            if(leftsum >= rightsum){
                splits++;
            }
        }

        return splits;
    }
}