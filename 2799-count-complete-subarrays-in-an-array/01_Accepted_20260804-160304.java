import java.util.*;

class Solution {
    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> distinct = new HashSet<>();
        for (int num : nums) {
            distinct.add(num);
        }

        int totalDistinct = distinct.size();
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {
            Set<Integer> set = new HashSet<>();

            for (int j = i; j < nums.length; j++) {
                set.add(nums[j]);

                if (set.size() == totalDistinct) {
                    ans++;
                }
            }
        }

        return ans;
    }
}