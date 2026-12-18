class Solution {
    public int alternateDigitSum(int n) {
        int sum = 0;
        int i = 0;
        int rev = 0;
        int x = 0;

        while(n>0){
            x = n%10;
            rev = rev*10+x;
            n = n/10;
        }


        while(rev>0){
            if(i%2==0){
                sum += rev%10;
            }
            else{
                sum -= rev%10;
            }
            rev = rev/10;
            i++;
        }
        return sum;
    }
}