class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int n = numChildren+1;
        int time = 0;

        while(n>0){
            if(numAdults>=4){
                numAdults-=4;
            }
            else{
                n-=(4-numAdults);
                numAdults=0;
            }

            if(n>8){
                n-=8;
            }
            else{
                return time;
            }

            time+=5;
        }
        return time;
    }
}