class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][][] dp=new int[n][2][2];
        for(int[][] i : dp) for(int[] j : i) Arrays.fill(j,-1);
        return helper(0,1,0,prices,dp);
    }
    int helper(int ind,int buy,int count,int[] prices,int[][][] dp){
        if(ind>=prices.length || count>=2) return 0;
        if(dp[ind][buy][count]!=-1) return dp[ind][buy][count];
        int profit=0;
        if(buy==1) profit=Math.max(helper(ind+1,0,count,prices,dp)-prices[ind],helper(ind+1,1,count,prices,dp));
        else profit=Math.max(helper(ind+1,1,count+1,prices,dp)+prices[ind],helper(ind+1,0,count,prices,dp));
        return dp[ind][buy][count]=profit;
    }
}