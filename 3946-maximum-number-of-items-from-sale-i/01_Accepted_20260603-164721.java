class Solution {

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] gain = new int[n];

        for (int i = 0; i < n; i++) {
            int fi = items[i][0];

            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % fi == 0) {
                    gain[i]++;
                }
            }
        }

        int[] value = new int[n];
        for (int i = 0; i < n; i++) {
            value[i] = gain[i] + 1;
        }

        int ans = 0;

        for (int minPrice = 1; minPrice <= 1500; minPrice++) {

            int[] dp = new int[budget + 1];
            int[] need = new int[budget + 1];

            Arrays.fill(dp, -1000000);
            Arrays.fill(need, -1);

            dp[0] = 0;
            need[0] = 0;

            for (int i = 0; i < n; i++) {

                int price = items[i][1];

                if (price < minPrice) continue;

                for (int c = budget; c >= price; c--) {

                    if (dp[c - price] == -1000000) continue;

                    int newVal = dp[c - price] + value[i];
                    int hasMin = need[c - price] | (price == minPrice ? 1 : 0);

                    if (newVal > dp[c]) {
                        dp[c] = newVal;
                        need[c] = hasMin;
                    }
                }
            }

            for (int cost = 0; cost <= budget; cost++) {
                if (need[cost] != 1) continue;

                ans = Math.max(
                    ans,
                    dp[cost] + (budget - cost) / minPrice
                );
            }
        }

        return ans;
    }
}