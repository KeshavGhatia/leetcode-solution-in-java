class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int[] i : dp) Arrays.fill(i,-1);
        int ans=helper(n-1,amount,coins,dp);
        return ans==Integer.MAX_VALUE ? -1 : ans;
    }
    int helper(int ind,int amount,int[] coins,int[][] dp){
        if(amount==0) return 0;
        if(ind==0) return amount%coins[0]==0 ? amount/coins[0] : Integer.MAX_VALUE;
        if(dp[ind][amount]!=-1) return dp[ind][amount];
        int x=Integer.MAX_VALUE;
        if(amount-coins[ind]>=0) x=helper(ind,amount-coins[ind],coins,dp);
        int pick= (x==Integer.MAX_VALUE) ? Integer.MAX_VALUE : x+1;
        int not_pick=helper(ind-1,amount,coins,dp);
        return dp[ind][amount]=Math.min(pick,not_pick);
    }
}