class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max = 0;
        long smax = 0;
        long third = 0;

        for(int i = 0; i<n; i++){
            if(Math.abs(nums[i])>Math.abs(max)){
                smax = max;
                max = nums[i];
            }
            else if(Math.abs(nums[i])>Math.abs(smax) && Math.abs(nums[i])<=Math.abs(max)){
                smax = nums[i];
            }
        }
        if((max*smax)<0){
            third = -100000;
        }
        else{
            third = 100000;
        }

        return max*smax*third;
    }
}