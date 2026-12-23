import java.util.*;

class Solution {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> map = new HashMap<>();

        // Count frequency of each answer
        for (int a : answers) {
            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        int ans = 0;

        for (int key : map.keySet()) {
            int freq = map.get(key);
            int groupSize = key + 1;

            // Number of groups required (Ceiling Division)
            int groups = (freq + groupSize - 1) / groupSize;

            ans += groups * groupSize;
        }

        return ans;
    }
}