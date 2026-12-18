class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;

        for(int i = 0; i<n; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(int i = 0; i<n; i++){
            if(map.get(nums[i])<=2){
                continue;
            }
            else{
                return false;
            }
        }
        
        return true;
    }
}