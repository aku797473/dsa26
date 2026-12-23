class Solution {
    private int[][] memo;
    private int[] suffix;
    private int n;

    public int stoneGameII(int[] piles) {
        n = piles.length;
        memo = new int[n][n + 1];
        suffix = new int[n + 1];

        // Build suffix sum
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }

        return dfs(0, 1);
    }

    private int dfs(int i, int M) {
        if (i >= n) return 0;

        // Can take all remaining piles
        if (i + 2 * M >= n) {
            return suffix[i];
        }

        if (memo[i][M] != 0) {
            return memo[i][M];
        }

        int best = 0;

        for (int X = 1; X <= 2 * M; X++) {
            best = Math.max(best,
                    suffix[i] - dfs(i + X, Math.max(M, X)));
        }

        memo[i][M] = best;
        return best;
    }
}