class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // Minimum right side me hai
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            }
            // Minimum left side ya mid par hai
            else if (nums[mid] < nums[right]) {
                right = mid;
            }
            // Duplicate case
            else {
                right--;
            }
        }

        return nums[left];
    }
}