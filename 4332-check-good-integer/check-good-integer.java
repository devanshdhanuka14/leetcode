class Solution {
    public boolean checkGoodInteger(int n) {
        int dig = 0;
        int sqr = 0;

        while(n!=0){
            int x = n%10;
            dig+=x;
            sqr+=x*x;
            n=n/10;
        }
        if((sqr-dig)>=50){
            return true;
        }
        
        return false;
    }
}