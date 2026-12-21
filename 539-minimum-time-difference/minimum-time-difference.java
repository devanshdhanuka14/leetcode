class Solution {
    public int findMinDifference(List<String> timePoints) {
        int min = 1000000000;
        int n = timePoints.size();
        int[] arr = new int[n];

        for(int i = 0; i<n; i++){
            String s1 = timePoints.get(i);
            int x1 = s1.charAt(0)-'0';
            int y1 = s1.charAt(1)-'0';
            int k1 = s1.charAt(3)-'0';
            int z1 = s1.charAt(4)-'0';

            int h1 = x1*10+y1;
            int m1 = k1*10+z1;
            int m11 = h1*60+m1;

            for(int j = i+1; j<n; j++){
                String s2 = timePoints.get(j);
                int x2 = s2.charAt(0)-'0';
                int y2 = s2.charAt(1)-'0';
                int k2 = s2.charAt(3)-'0';
                int z2 = s2.charAt(4)-'0';

                int h2 = x2*10+y2;
                int m2 = k2*10+z2;
                int m22 = h2*60+m2;

                int diff = Math.abs(m11-m22);
                diff = Math.min(diff,1440-diff);
                min = Math.min(min, diff);
            }
        }
        return min;
    }
}