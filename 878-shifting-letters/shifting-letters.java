class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        StringBuilder sb = new StringBuilder();

        for (int i = shifts.length - 2; i >= 0; i--) {
            shifts[i] = (shifts[i] + shifts[i + 1]) % 26;
        }

        shifts[shifts.length - 1] %= 26;

        for (int i = 0; i < s.length(); i++) {
            int x = (s.charAt(i) - 'a' + shifts[i]) % 26;
            char ch = (char) (x + 'a');
            sb.append(ch);
        }

        return sb.toString();
    }
}