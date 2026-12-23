class Solution {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] >= target) {
                right = mid - 1;   // move left
            } else {
                left = mid + 1;    // move right
            }
        }
        return left;   // ceiling index
    }
}
