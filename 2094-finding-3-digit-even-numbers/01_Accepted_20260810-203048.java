class Solution {
    public int[] findEvenNumbers(int[] digits) {
        boolean[] used = new boolean[1000];
        int count = 0;

        // Mark every valid 3-digit even number
        for (int i = 0; i < digits.length; i++) {
            for (int j = 0; j < digits.length; j++) {
                for (int k = 0; k < digits.length; k++) {

                    // Same index cannot be used twice
                    if (i == j || j == k || i == k) {
                        continue;
                    }

                    // First digit cannot be 0
                    if (digits[i] == 0) {
                        continue;
                    }

                    // Last digit must be even
                    if (digits[k] % 2 != 0) {
                        continue;
                    }

                    int num = digits[i] * 100
                            + digits[j] * 10
                            + digits[k];

                    if (!used[num]) {
                        used[num] = true;
                        count++;
                    }
                }
            }
        }

        int[] ans = new int[count];
        int index = 0;

        for (int num = 100; num <= 998; num++) {
            if (used[num]) {
                ans[index++] = num;
            }
        }

        return ans;
    }
}