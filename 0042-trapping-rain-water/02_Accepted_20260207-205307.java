class Solution {
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                // Work on left side
                if (height[left] >= leftMax) {
                    leftMax = height[left]; // update boundary
                } else {
                    water += leftMax - height[left]; // trapped water
                }
                left++;
            } else {
                // Work on right side
                if (height[right] >= rightMax) {
                    rightMax = height[right]; // update boundary
                } else {
                    water += rightMax - height[right]; // trapped water
                }
                right--;
            }
        }

        return water;
    }
}
