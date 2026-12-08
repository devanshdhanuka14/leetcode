class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        long totalsum = 0;
        long leftsum = 0;
        long rightsum = 0;

        for(int i = 0; i<n; i++){
            totalsum += nums[i];
        }

        for(int i = 0; i<n; i++){
            if(i == 0){
                leftsum = 0;
            }
            else{
                leftsum += nums[i-1];
            }

            if(i == n-1){
                rightsum = 0;
            }
            else{
                rightsum = totalsum - leftsum - nums[i];
            }

            if(leftsum == rightsum){
                return i;
            }
        }

        return -1;
    }
}