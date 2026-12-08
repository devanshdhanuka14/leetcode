class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        boolean[] bucket = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {

                if (i > 0 && bucket[i - 1]) {
                    continue;
                }

                if (i < n - 1 && hamsters.charAt(i + 1) == '.') {
                    bucket[i + 1] = true;
                    count++;
                }
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    bucket[i - 1] = true;
                    count++;
                }
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}