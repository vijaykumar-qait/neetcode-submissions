class Solution {
    public int maxProfit(int[] prices) {
        int maxProft = 0;
        int buyValue = prices[0];

        for ( int i=1; i<prices.length; i++ ) {
            int profit = prices[i] - buyValue;
            if ( profit > maxProft ) {
                maxProft = profit;
            }
            if ( prices[i] < buyValue ) {
                buyValue = prices[i];
            }
        }
        return maxProft;
    }
}
