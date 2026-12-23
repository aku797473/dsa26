
class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        
        int m = mat.length;
        int n = mat[0].length;

        int[][] arr = new int[m][2];

        // Count soldiers in each row
        for (int i = 0; i < m; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    count++;
                }
            }

            arr[i][0] = count; // soldiers
            arr[i][1] = i;     // row index
        }

        // Sort by soldiers, then by row index
        java.util.Arrays.sort(arr, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }

            return a[0] - b[0];
        });

        // Store first k weakest row indices
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = arr[i][1];
        }

        return result;
    }
}
