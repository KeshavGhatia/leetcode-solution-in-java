class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp=new int[prices.length][2];
        for(int[] i : dp) Arrays.fill(i,-1);
        return helper(0,1,prices,dp);
    }
    int helper(int ind,int buy,int[] prices,int[][] dp){
        if(ind==prices.length) return 0;
        if(dp[ind][buy]!=-1) return dp[ind][buy];
        int profit=0;
        if(buy==1){
            profit=Math.max(helper(ind+1,0,prices,dp)-prices[ind],helper(ind+1,1,prices,dp));
            dp[ind][1]=profit;
        }
        else{
            profit=Math.max(helper(ind+1,1,prices,dp)+prices[ind],helper(ind+1,0,prices,dp));
            dp[ind][0]=profit;
        }
        return profit;
    }
}