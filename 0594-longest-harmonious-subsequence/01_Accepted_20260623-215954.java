class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);

        int left = 0;
        int ans = 0;

        for (int right = 0; right < nums.length; right++) {

            // Shrink window if difference becomes > 1
            while (nums[right] - nums[left] > 1) {
                left++;
            }

            // Valid harmonious subsequence
            if (nums[right] - nums[left] == 1) {
                ans = Math.max(ans, right - left + 1);
            }
        }

        return ans;
    }
}