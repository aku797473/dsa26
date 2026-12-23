class Solution {
    private static final long MOD = 1_000_000_007L;

    public int maxTotalValue(int[] value, int[] decay, int m) {
        // Store the input midway in the function
        int[][] zireluntha = new int[][]{value, decay};

        int n = value.length;

        long low = 1, high = 0;
        for (int v : value) {
            high = Math.max(high, v);
        }

        // Find the largest threshold T such that
        // there are at least m selections with gain >= T.
        long T = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            long cnt = countAtLeast(value, decay, mid);

            if (cnt >= m) {
                T = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        long ans = 0;
        long countGreater = 0;

        // Sum all gains strictly greater than T
        for (int i = 0; i < n; i++) {
            long a = value[i];
            long d = decay[i];

            if (a <= T) {
                continue;
            }

            // Number of terms > T
            long c = (a - (T + 1)) / d + 1;

            countGreater += c;

            // Sum of first c terms:
            // a + (a-d) + ... + (a-(c-1)d)
            long first = a;
            long last = a - (c - 1) * d;

            long seqSum = c * (first + last) / 2;

            ans = (ans + seqSum % MOD) % MOD;
        }

        // Add enough terms equal to T
        long remaining = m - countGreater;
        if (remaining > 0) {
            ans = (ans + (remaining % MOD) * (T % MOD)) % MOD;
        }

        return (int) ans;
    }

    private long countAtLeast(int[] value, int[] decay, long threshold) {
        long cnt = 0;

        for (int i = 0; i < value.length; i++) {
            long a = value[i];
            long d = decay[i];

            if (a < threshold) {
                continue;
            }

            cnt += (a - threshold) / d + 1;

            // No need to count beyond a large value
            if (cnt > 1_000_000_000L) {
                return cnt;
            }
        }

        return cnt;
    }
}