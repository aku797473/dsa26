class Solution {
    public int maxBuilding(int n, int[][] restrictions) {

        int m = restrictions.length;

        // No restrictions
        if (m == 0) {
            return n - 1;
        }

        // Add building 1 restriction
        int[][] arr = new int[m + 1][2];

        arr[0][0] = 1;
        arr[0][1] = 0;

        for (int i = 0; i < m; i++) {
            arr[i + 1] = restrictions[i];
        }

        // Sort by building id
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        int len = arr.length;

        // Left to Right
        for (int i = 1; i < len; i++) {
            int dist = arr[i][0] - arr[i - 1][0];

            arr[i][1] = Math.min(
                    arr[i][1],
                    arr[i - 1][1] + dist
            );
        }

        // Right to Left
        for (int i = len - 2; i >= 0; i--) {
            int dist = arr[i + 1][0] - arr[i][0];

            arr[i][1] = Math.min(
                    arr[i][1],
                    arr[i + 1][1] + dist
            );
        }

        int ans = 0;

        // Maximum peak between restrictions
        for (int i = 1; i < len; i++) {

            int x1 = arr[i - 1][0];
            int h1 = arr[i - 1][1];

            int x2 = arr[i][0];
            int h2 = arr[i][1];

            int dist = x2 - x1;

            ans = Math.max(
                    ans,
                    (h1 + h2 + dist) / 2
            );
        }

        // Buildings after last restriction
        ans = Math.max(
                ans,
                arr[len - 1][1] + (n - arr[len - 1][0])
        );

        return ans;
    }
} 