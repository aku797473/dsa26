import java.util.*;

class Solution {
    public int minSumOfLengths(int[] arr, int target) {

        int n = arr.length;
        int INF = n + 1;

        // best[i] = minimum length of a valid subarray
        // completely inside indices 0 to i
        int[] best = new int[n];

        Arrays.fill(best, INF);

        int left = 0;
        int sum = 0;
        int answer = INF;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            // Shrink window if sum becomes greater than target
            while (sum > target) {
                sum -= arr[left];
                left++;
            }

            // Current window has sum = target
            if (sum == target) {

                int length = right - left + 1;

                // Find previous non-overlapping subarray
                // Previous one must end before 'left'
                if (left > 0 && best[left - 1] != INF) {
                    answer = Math.min(
                        answer,
                        length + best[left - 1]
                    );
                }

                // Current subarray can be the best till right
                if (right == 0) {
                    best[right] = length;
                } else {
                    best[right] = Math.min(
                        best[right - 1],
                        length
                    );
                }

            } else {

                // No current valid subarray
                if (right > 0) {
                    best[right] = best[right - 1];
                }
            }
        }

        return answer == INF ? -1 : answer;
    }
}

