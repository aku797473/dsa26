class Solution {
    public int countCommas(int n) {
        int count = 0;
        int power = 1000;

        while (power <= n) {
            count += n - power + 1;

            if (power > n / 1000) {
                break;
            }

            power *= 1000;
        }

        return count;
    }
}