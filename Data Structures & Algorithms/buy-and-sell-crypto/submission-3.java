class Solution {
    public int maxProfit(int[] prices) {
        int l = 0, profit = 0;
        int r = l + 1;
        while( r < prices.length){
            if(prices[l] < prices[r]){
                profit = Math.max(profit, prices[r] - prices[l]);
            } else {
                //price r is less so shift
                l = r;
            }
            r++;
        }
        return profit;
    }
}
