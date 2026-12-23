class Solution {
    public int maxSubArray(int[] nums) {
        int windowSum = 0;
        int largest = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            windowSum += nums[i];

            if (windowSum > largest) {
                largest = windowSum;   
            }

            if (windowSum < 0) {
                windowSum = 0;         
            }
        }

        return largest;
    }
}
