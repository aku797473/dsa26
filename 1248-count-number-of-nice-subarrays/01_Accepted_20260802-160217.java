import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int oddCount = 0;
        int ans = 0;

        for (int num : nums) {
            if ((num & 1) == 1) {
                oddCount++;
            }

            ans += map.getOrDefault(oddCount - k, 0);

            map.put(oddCount, map.getOrDefault(oddCount, 0) + 1);
        }

        return ans;
    }
}