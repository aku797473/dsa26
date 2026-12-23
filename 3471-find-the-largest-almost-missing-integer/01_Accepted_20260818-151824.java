class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;
        int[] freq = new int[101];

        for (int i = 0; i <= n - k; i++) {
            boolean[] seen = new boolean[101];

            for (int j = i; j < i + k; j++) {
                if (!seen[nums[j]]) {
                    freq[nums[j]]++;
                    seen[nums[j]] = true;
                }
            }
        }

        int ans = -1;

        for (int num = 0; num <= 100; num++) {
            if (freq[num] == 1) {
                ans = num;
            }
        }

        return ans;
    }
}