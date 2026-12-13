class Solution {
    public int maxDistance(int[] colors) {
        int l = 0;
        int r = 0;
        int distance = 0;

        for(int i = colors.length-1; i>=0 ;i--){
            if(colors[i]!=colors[0]){
                r = i;
                break;
            }
        }
        for(int i = 0 ; i<colors.length ;i++){
            if(colors[i]!=colors[colors.length-1]){
                l = colors.length-1-i;
                break;
            }
        }
        distance = Math.max(l,r);
        return distance;
    }
}