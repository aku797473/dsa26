import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] it : items) {
            freq[it[0]]++;
            minPrice = Math.min(minPrice, it[1]);
        }

        int[] multiples = new int[n + 1];

        for (int d = 1; d <= n; d++) {
            for (int m = d; m <= n; m += d) {
                multiples[d] += freq[m];
            }
        }

        Map<Integer, Long> batches = new HashMap<>();

        for (int[] it : items) {
            int factor = it[0];
            int price = it[1];

            long gain = multiples[factor] - 1L;

            if (gain > 0) {
                batches.put(price,
                        batches.getOrDefault(price, 0L) + gain);
            }
        }

        List<long[]> arr = new ArrayList<>();

        for (Map.Entry<Integer, Long> e : batches.entrySet()) {
            arr.add(new long[]{e.getKey(), e.getValue()});
        }

        arr.sort((a, b) -> Long.compare(a[0], b[0]));

        long ans = budget / minPrice;

        long spent = 0;
        long bonusTaken = 0;

        for (long[] cur : arr) {
            long price = cur[0];
            long cnt = cur[1];

            long canBuy = Math.min(cnt, (budget - spent) / price);

            if (canBuy > 0) {
                spent += canBuy * price;
                bonusTaken += canBuy;

                ans = Math.max(
                    ans,
                    2L * bonusTaken +
                    (budget - spent) / minPrice
                );
            }
        }

        return (int) ans;
    }
}