class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int n = nums.length;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            // Starting element must be even and <= threshold
            if (nums[i] % 2 == 0 && nums[i] <= threshold) {
                int len = 1;
                int j = i;

                while (j + 1 < n
                        && nums[j + 1] <= threshold
                        && (nums[j] % 2 != nums[j + 1] % 2)) {
                    len++;
                    j++;
                }

                maxLen = Math.max(maxLen, len);
            }
        }

        return maxLen;
    }
}