class Solution {
    public int countEven(int num) {
        int count = 0;

        for(int i = 1; i<=num; i++){
            int x = i;
            if(x>9){
                int sum = 0;
                int rem = 0;
                while(x>0){
                    rem = x%10;
                    x = x/10;
                    sum += rem;
                }
                if(sum%2==0){
                    count++;
                }
            }
            else if(x%2==0){
                    count++;
                }
        }
        return count;
    }
}