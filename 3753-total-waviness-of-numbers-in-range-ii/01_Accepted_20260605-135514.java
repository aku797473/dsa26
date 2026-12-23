class Solution {

    private String num;
    private Node[][][][] memo;

    class Node {
        long cnt;
        long sum;

        Node(long cnt, long sum) {
            this.cnt = cnt;
            this.sum = sum;
        }
    }

    public long totalWaviness(long num1, long num2) {
        return solve(num2) - solve(num1 - 1);
    }

    private long solve(long x) {
        if (x <= 0) return 0;

        num = String.valueOf(x);
        int n = num.length();

        memo = new Node[n][11][11][2];

        return dfs(0, 10, 10, 0, true).sum;
    }

    private Node dfs(int pos, int prev1, int prev2,
                     int started, boolean tight) {

        if (pos == num.length()) {
            return new Node(1, 0);
        }

        if (!tight && memo[pos][prev1][prev2][started] != null) {
            return memo[pos][prev1][prev2][started];
        }

        int limit = tight ? num.charAt(pos) - '0' : 9;

        long totalCnt = 0;
        long totalSum = 0;

        for (int d = 0; d <= limit; d++) {

            boolean nextTight = tight && (d == limit);

            if (started == 0 && d == 0) {
                Node nxt = dfs(pos + 1, 10, 10, 0, nextTight);

                totalCnt += nxt.cnt;
                totalSum += nxt.sum;
            } else {

                int add = 0;

                if (started == 1 && prev2 != 10) {
                    if ((prev1 > prev2 && prev1 > d) ||
                        (prev1 < prev2 && prev1 < d)) {
                        add = 1;
                    }
                }

                int newPrev2 = prev1;
                int newPrev1 = d;

                Node nxt = dfs(
                        pos + 1,
                        newPrev1,
                        newPrev2,
                        1,
                        nextTight
                );

                totalCnt += nxt.cnt;
                totalSum += nxt.sum + nxt.cnt * add;
            }
        }

        Node ans = new Node(totalCnt, totalSum);

        if (!tight) {
            memo[pos][prev1][prev2][started] = ans;
        }

        return ans;
    }
}