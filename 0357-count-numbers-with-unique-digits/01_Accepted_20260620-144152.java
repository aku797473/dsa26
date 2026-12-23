class Solution {
    public int countNumbersWithUniqueDigits(int n) {

        if (n == 0) {
            return 1;
        }

        int ans = 10;      // n = 1
        int unique = 9;    // count of current length
        int available = 9; // remaining digits

        for (int i = 2; i <= n && available > 0; i++) {
            unique *= available;
            ans += unique;
            available--;
        }

        return ans;
    }
}