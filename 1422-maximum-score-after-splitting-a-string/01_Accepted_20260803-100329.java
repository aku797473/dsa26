class Solution {
    public int maxScore(String s) {
        int rightOnes = 0;

        // Count total number of 1's
        for (char c : s.toCharArray()) {
            if (c == '1') {
                rightOnes++;
            }
        }

        int leftZeros = 0;
        int ans = 0;

        // Split before the last character
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == '0') {
                leftZeros++;
            } else {
                rightOnes--;
            }

            ans = Math.max(ans, leftZeros + rightOnes);
        }

        return ans;
    }
}