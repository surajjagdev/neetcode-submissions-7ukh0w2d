class Solution {
    public int maxProfit(int[] prices) {
        int maxP = 0;


        // we should aim to buy the stock for the least amount
        int buyPrice = Integer.MAX_VALUE;

        for(int price: prices) {
            buyPrice = Math.min(buyPrice, price);
            int profit = price - buyPrice;

            maxP = Math.max(maxP, profit);
        }


        return maxP;
    }
}
