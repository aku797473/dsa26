class Solution {
    public int longestBalanced(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            HashSet<Integer> seen = new HashSet<>();
            int evenCount = 0;
            int oddCount = 0;

            for (int j = i; j < n; j++) {

                if (seen.add(nums[j])) {

                    if ((nums[j] & 1) == 0) {
                        evenCount++;
                    } else {
                        oddCount++;
                    }
                }

                if (evenCount == oddCount) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }

        return ans;
    }
}