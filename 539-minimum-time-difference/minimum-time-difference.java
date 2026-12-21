class Solution {
    public int findMinDifference(List<String> timePoints) {
        int min = 1000000000;
        int n = timePoints.size();
        int[] arr = new int[n];

        for(int i = 0; i<n; i++){
            String s = timePoints.get(i);
            int x = s.charAt(0)-'0';
            int y = s.charAt(1)-'0';
            int k = s.charAt(3)-'0';
            int z = s.charAt(4)-'0';

            int h = x*10+y;
            int m = k*10+z;
            int m1 = h*60+m;
            
            arr[i]=m1;
        }

        Arrays.sort(arr);

        for(int i = 0; i<n-1; i++){
            int diff = Math.abs(arr[i]-arr[i+1]);
            diff = Math.min(diff,1440-diff);
            min = Math.min(min, diff);
        }
        min = Math.min(min, 1440-(arr[n-1]-arr[0]));  // circular time difference between the last and the first elemnt also needs to be checked

        return min;
    }
}