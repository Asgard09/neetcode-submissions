class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit = 0; //window
        int buy = 0; //left

        for (int sell = 1 /*right */; sell < n; sell++) {
            if (prices[sell] < prices[buy]) {
                prices[buy] = prices[sell];
            }
            profit = Math.max(profit, prices[sell] - prices[buy]);
        }

        return profit;
    }
}
