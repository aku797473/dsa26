import java.util.*;

class Solution {
    public int[] maximumMEX(int[] nums) {
        int n = nums.length;

        int[] freq = new int[n + 2];

        for (int x : nums) {
            if (x <= n) {
                freq[x]++;
            }
        }

        List<Integer> ans = new ArrayList<>();

        int idx = 0;

        while (idx < n) {

            int mex = 0;
            while (freq[mex] > 0) {
                mex++;
            }

            if (mex == 0) {
                ans.add(0);

                if (nums[idx] <= n) {
                    freq[nums[idx]]--;
                }

                idx++;
                continue;
            }

            ans.add(mex);

            boolean[] seen = new boolean[mex];
            int need = mex;

            while (need > 0) {
                int val = nums[idx];

                if (val < mex && !seen[val]) {
                    seen[val] = true;
                    need--;
                }

                if (val <= n) {
                    freq[val]--;
                }

                idx++;
            }
        }

        int[] res = new int[ans.size()];

        for (int i = 0; i < ans.size(); i++) {
            res[i] = ans.get(i);
        }

        return res;
    }
}