class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int next_not_buy=0;
        int next_buy=0;
        int curr_buy;
        int curr_not_buy;
        for(int ind=n-1;ind>=0;ind--){
            curr_buy=Math.max(next_not_buy-prices[ind],next_buy);
            curr_not_buy=Math.max(next_buy+prices[ind],next_not_buy);
            next_not_buy=curr_not_buy;
            next_buy=curr_buy;
        }
        return next_buy;
    }
}