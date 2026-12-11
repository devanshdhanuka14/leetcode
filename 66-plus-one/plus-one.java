class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int k = n-1;

        while(k>=0){
            if(digits[k]!=9){
                digits[k]++;
                return digits;
            }
            else{
                digits[k]=0;
                k--;
            }
        }
        int[] arr = new int[n+1];
        arr[0]=1;
        return arr;
    }

}
