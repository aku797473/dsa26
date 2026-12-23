class Solution {
    public int maxCompatibilitySum(int[][] students, int[][] mentors) {
        int m = students.length;
        int n = students[0].length;

        int[][] score = new int[m][m];

        // Compatibility score calculate karo
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = 0; k < n; k++) {
                    if (students[i][k] == mentors[j][k]) {
                        score[i][j]++;
                    }
                }
            }
        }

        int[] dp = new int[1 << m];
        
        for (int mask = 0; mask < (1 << m); mask++) {
            int student = Integer.bitCount(mask);

            if (student == m) {
                continue;
            }

            for (int mentor = 0; mentor < m; mentor++) {
                if ((mask & (1 << mentor)) == 0) {
                    int newMask = mask | (1 << mentor);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[student][mentor]
                    );
                }
            }
        }

        return dp[(1 << m) - 1];
    }
}