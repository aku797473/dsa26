class Solution {
    public long[] resultArray(int[] nums, int k) {

        long[] result = new long[k];
        long[] dp = new long[k];

        for (int num : nums) {

            int value = num % k;

            long[] newDp = new long[k];

            // Current element alone
            newDp[value]++;

            // Extend previous subarrays
            for (int r = 0; r < k; r++) {

                int newRemainder = (r * value) % k;

                newDp[newRemainder] += dp[r];
            }

            dp = newDp;

            // Add all subarrays ending at current index
            for (int r = 0; r < k; r++) {
                result[r] += dp[r];
            }
        }

        return result;
    }
}