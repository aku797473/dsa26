import java.util.*;

class Solution {

    public long sumOfLargestPrimes(String s) {

        Set<Long> primes = new HashSet<>();

        int n = s.length();

        // Generate all substrings
        for (int i = 0; i < n; i++) {

            long num = 0;

            for (int j = i; j < n; j++) {

                num = num * 10 + (s.charAt(j) - '0');

                if (isPrime(num)) {
                    primes.add(num);
                }
            }
        }

        // Max heap
        PriorityQueue<Long> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        pq.addAll(primes);

        long ans = 0;

        // Take at most 3 largest unique primes
        for (int i = 0; i < 3 && !pq.isEmpty(); i++) {
            ans += pq.poll();
        }

        return ans;
    }

    private boolean isPrime(long num) {

        if (num < 2) {
            return false;
        }

        for (long i = 2; i * i <= num; i++) {

            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
}