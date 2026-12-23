class Solution {
    public int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int price : prices) {

            // minimum buying price
            minPrice = Math.min(minPrice, price);

            // maximum profit
            maxProfit = Math.max(maxProfit, price - minPrice);
        }

        return maxProfit;
    }
}