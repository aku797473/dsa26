class Solution {
    public int uniqueXorTriplets(int[] nums) {
        // Deduplicate values
        boolean[] seen = new boolean[1501];
        int[] values = new int[1501];
        int m = 0;
        int max = 0;

        for (int x : nums) {
            if (!seen[x]) {
                seen[x] = true;
                values[m++] = x;
                max = Math.max(max, x);
            }
        }

        int size = 1;
        while (size <= max) size <<= 1;

        boolean[] pairXor = new boolean[size];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                pairXor[values[i] ^ values[j]] = true;
            }
        }

        boolean[] tripletXor = new boolean[size];
        for (int x = 0; x < size; x++) {
            if (!pairXor[x]) continue;
            for (int i = 0; i < m; i++) {
                tripletXor[x ^ values[i]] = true;
            }
        }

        int ans = 0;
        for (boolean b : tripletXor) {
            if (b) ans++;
        }

        return ans;
    }
}