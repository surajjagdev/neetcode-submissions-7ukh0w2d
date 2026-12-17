class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int buyPrice = Integer.MAX_VALUE;

        // we go through each day, and set as buy price
        // and set as sell price
        for(int price: prices) {
            buyPrice = Math.min(buyPrice, price);
            int s = price - buyPrice;
            profit = Math.max(s, profit);
        }

        return profit;
    }
}
