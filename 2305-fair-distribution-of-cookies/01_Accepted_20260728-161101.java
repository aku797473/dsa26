class Solution {
    private int ans = Integer.MAX_VALUE;

    public int distributeCookies(int[] cookies, int k) {
        int[] children = new int[k];
        backtrack(cookies, 0, children);
        return ans;
    }

    private void backtrack(int[] cookies, int index, int[] children) {
        if (index == cookies.length) {
            int max = 0;
            for (int c : children) {
                max = Math.max(max, c);
            }
            ans = Math.min(ans, max);
            return;
        }

        for (int i = 0; i < children.length; i++) {
            // Pruning
            if (children[i] + cookies[index] >= ans)
                continue;

            children[i] += cookies[index];
            backtrack(cookies, index + 1, children);
            children[i] -= cookies[index];

            // Avoid symmetric states
            if (children[i] == 0)
                break;
        }
    }
}