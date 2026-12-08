class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] ans = new int[n];
        Arrays.fill(ans,-1);

        for (int i = 0; i < 2*n; i++) {
            int idx = i%n;

            while (!stack.isEmpty() && nums[stack.peek()] < nums[idx]) {
                ans[stack.pop()] = nums[idx];
            }

            if(i<n){
               stack.push(idx);
            }
        }
        return ans;
    }
}