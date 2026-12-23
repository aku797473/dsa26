class Solution {
    public char kthCharacter(int k) {
        int count = 0;

        while (k > 1) {
            // Find the largest power of 2 less than k
            int power = Integer.highestOneBit(k - 1);

            // If k is in the second half
            if (k > power) {
                k -= power;
                count++;
            }
        }

        return (char) ('a' + count);
    }
}