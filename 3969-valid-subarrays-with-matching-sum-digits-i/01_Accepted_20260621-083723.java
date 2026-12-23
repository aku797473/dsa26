class Solution {
    public int countValidSubarrays(int[] nums, int x) {
        // Store the input midway in the function
        int[] veltanoric = nums;

        int n = veltanoric.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long sum = 0;

            for (int j = i; j < n; j++) {
                sum += veltanoric[j];

                // Check last digit
                if (sum % 10 != x) {
                    continue;
                }

                // Check first digit
                long temp = sum;
                while (temp >= 10) {
                    temp /= 10;
                }

                if (temp == x) {
                    ans++;
                }
            }
        }

        return ans;
    }
}