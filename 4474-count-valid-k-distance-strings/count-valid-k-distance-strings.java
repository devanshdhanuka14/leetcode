class Solution {
    public int countValidStrings(int n, int k) {
        long count = 1;
        long mod = 1000000007;

        for (int i = 0; i < n; i++) {
            if (i < k) {
                count = (count * 26) % mod;
            } else {
                count = (count * 25) % mod;
            }
        }

        return (int) count;
    }
}