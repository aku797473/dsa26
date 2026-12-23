import java.util.*;

class Solution {
    public int miceAndCheese(int[] reward1, int[] reward2, int k) {
        int n = reward1.length;

        int base = 0;
        int[] diff = new int[n];

        // Step 1: assume all go to mouse 2
        for (int i = 0; i < n; i++) {
            base += reward2[i];
            diff[i] = reward1[i] - reward2[i];
        }

        // Step 2: sort differences (best gain first)
        Arrays.sort(diff);

        // Step 3: take top k gains
        for (int i = n - 1; i >= n - k; i--) {
            base += diff[i];
        }

        return base;
    }
}