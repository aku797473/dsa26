import java.util.*;

class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;

        // Store {value, original index}
        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        // Sort by value
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int[] ans = new int[n];

        int i = 0;

        while (i < n) {
            int j = i;

            // Find one connected group
            while (j + 1 < n && arr[j + 1][0] - arr[j][0] <= limit) {
                j++;
            }

            // Original indices of this group
            int[] indices = new int[j - i + 1];

            for (int k = i; k <= j; k++) {
                indices[k - i] = arr[k][1];
            }

            // Smaller original index gets smaller value
            Arrays.sort(indices);

            for (int k = 0; k < indices.length; k++) {
                ans[indices[k]] = arr[i + k][0];
            }

            i = j + 1;
        }

        return ans;
    }
}