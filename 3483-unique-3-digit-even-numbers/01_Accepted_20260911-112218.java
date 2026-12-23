
class Solution {
    public int totalNumbers(int[] digits) {

        int[] freq = new int[10];

        // Count how many times each digit occurs
        for (int digit : digits) {
            freq[digit]++;
        }

        int count = 0;

        // Check every 3-digit number
        for (int num = 100; num <= 999; num++) {

            // Must be even
            if (num % 2 != 0) {
                continue;
            }

            int a = num / 100;          // hundreds digit
            int b = (num / 10) % 10;   // tens digit
            int c = num % 10;          // ones digit

            // Use a temporary frequency array
            int[] used = new int[10];

            used[a]++;
            used[b]++;
            used[c]++;

            boolean possible = true;

            for (int i = 0; i <= 9; i++) {
                if (used[i] > freq[i]) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                count++;
            }
        }

    return count;
    }
}