class Solution {
    public int minimumSum(int num) {
        int[] arr = new int[4];
        int sum = 0;

        for(int i = 3; i>=0; i--){
            int x = num%10;
            num = num/10;

            arr[i] = x;
        }
        
        Arrays.sort(arr);
        sum=(arr[0]*10+arr[2])+(arr[1]*10+arr[3]);
        
        return sum;
    }
}