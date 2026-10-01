class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        int[][] dp=new int[n][2];
        for(int[] i : dp) Arrays.fill(i,-1);
        return helper(0,1,fee,prices,dp);
    }
    int helper(int ind,int buy,int fee,int[] prices,int[][] dp){
        if(ind==prices.length) return 0;
        if(dp[ind][buy]!=-1) return dp[ind][buy];
        if(buy==1) dp[ind][buy]=Math.max(helper(ind+1,0,fee,prices,dp)-prices[ind]-fee,helper(ind+1,1,fee,prices,dp));
        else dp[ind][buy]=Math.max(helper(ind+1,1,fee,prices,dp)+prices[ind],helper(ind+1,0,fee,prices,dp));
        return dp[ind][buy];
    }
}