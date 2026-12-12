class Solution {
    public int countKDifference(int[] nums, int k) {
        int count = 0;
        for(int i = 0; i<nums.length-1; i++){
            for(int j = i+1; j<nums.length; j++){
                if((nums[i]-nums[j])>0 && nums[i]-nums[j]==k){
                    count++;
                }
                else if((nums[i]-nums[j])<0 && nums[i]-nums[j]==-k){
                    count++;
                }
            }
        }
        return count;
    }
}