class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i<operations.length; i++){
            int oldv = operations[i][0];
            int newv = operations[i][1];

            int index = map.get(oldv);
            nums[index] = newv;
            map.remove(oldv);
            map.put(newv,index);
        }
        return nums;
    }
}