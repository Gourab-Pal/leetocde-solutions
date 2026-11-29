class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int p1 = 0;
        int p2 = p1+1;
        int maxProfit = 0;

        while(p2<n) {
            if(prices[p2]>prices[p1]) {
                int profit = prices[p2] - prices[p1];
                maxProfit = Math.max(maxProfit, profit);
                p2++;
            } else {
                p1 = p2;
                p2++;
            }
        }

        return maxProfit;
    }
}