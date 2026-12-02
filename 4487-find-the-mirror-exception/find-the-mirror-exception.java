class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int i = 0; i<nums.length; i++){
            int x = reverse(nums[i]);
            if(set.contains(x)){
                continue;
            }
            else{
                return nums[i];
            }
        }
        return -1;
    }

    public int reverse(int n){
        int num = 0;

        while (n != 0) {
            int digit = n%10;
            num=num*10+digit;
            n/=10; 
        }

        return num;
    }
}